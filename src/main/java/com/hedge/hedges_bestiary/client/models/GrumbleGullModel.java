package com.hedge.hedges_bestiary.client.models;


import com.hedge.hedges_bestiary.client.animations.GenericPosesAnimation;
import com.hedge.hedges_bestiary.client.animations.DawnDoveAnimation;
import com.hedge.hedges_bestiary.client.EntityLayers;
import com.hedge.hedges_bestiary.client.animations.GrumbleGullAnimation;
import com.hedge.hedges_bestiary.entity.living.GrumbleGullEntity;
import net.minecraft.client.model.geom.ModelLayerLocation;
import net.minecraft.client.model.geom.ModelPart;
import net.minecraft.client.model.geom.PartPose;
import net.minecraft.client.model.geom.builders.*;
import net.minecraft.util.Mth;

public class GrumbleGullModel extends HBModel<GrumbleGullEntity> {
	// This layer location should be baked with EntityRendererProvider.Context in the entity renderer and passed into this model's constructor
	public static final ModelLayerLocation LAYER_LOCATION = EntityLayers.GRUMBLE_GULL_LAYER;
	private final ModelPart root;
	private final ModelPart flycontrol;
	private final ModelPart body;
	private final ModelPart neck;
	private final ModelPart head;
	private final ModelPart jaw;
	private final ModelPart tail;
	private final ModelPart tail2;
	private final ModelPart leftwing;
	private final ModelPart leftwing2;
	private final ModelPart rightwing;
	private final ModelPart rightwing2;
	private final ModelPart leftleg;
	private final ModelPart leftfoot;
	private final ModelPart leftclaw;
	private final ModelPart rightleg;
	private final ModelPart rightfoot;
	private final ModelPart rightclaw;

	public GrumbleGullModel(ModelPart root) {
		super(0.5f, 24);
		this.root = root.getChild("root");
		this.flycontrol = this.root.getChild("flycontrol");
		this.body = this.flycontrol.getChild("body");
		this.neck = this.body.getChild("neck");
		this.head = this.neck.getChild("head");
		this.jaw = this.head.getChild("jaw");
		this.tail = this.body.getChild("tail");
		this.tail2 = this.tail.getChild("tail2");
		this.leftwing = this.body.getChild("leftwing");
		this.leftwing2 = this.leftwing.getChild("leftwing2");
		this.rightwing = this.body.getChild("rightwing");
		this.rightwing2 = this.rightwing.getChild("rightwing2");
		this.leftleg = this.flycontrol.getChild("leftleg");
		this.leftfoot = this.leftleg.getChild("leftfoot");
		this.leftclaw = this.leftleg.getChild("leftclaw");
		this.rightleg = this.flycontrol.getChild("rightleg");
		this.rightfoot = this.rightleg.getChild("rightfoot");
		this.rightclaw = this.rightleg.getChild("rightclaw");
	}

	public static LayerDefinition createBodyLayer() {
		MeshDefinition meshdefinition = new MeshDefinition();
		PartDefinition partdefinition = meshdefinition.getRoot();

		PartDefinition root = partdefinition.addOrReplaceChild("root", CubeListBuilder.create(), PartPose.offset(0.0F, -9.0F, 0.0F));

		PartDefinition flycontrol = root.addOrReplaceChild("flycontrol", CubeListBuilder.create(), PartPose.offset(0.0F, -13.0F, 0.0F));

		PartDefinition body = flycontrol.addOrReplaceChild("body", CubeListBuilder.create().texOffs(0, 36).addBox(-11.5F, -23.0F, -23.0F, 23.0F, 23.0F, 26.0F, new CubeDeformation(0.0F)), PartPose.offset(0.0F, 29.0F, 7.0F));

		PartDefinition feathers_r1 = body.addOrReplaceChild("feathers_r1", CubeListBuilder.create().texOffs(74, 156).mirror().addBox(0.0F, 0.0F, -3.5F, 0.0F, 6.0F, 14.0F, new CubeDeformation(0.0F)).mirror(false), PartPose.offsetAndRotation(-11.5F, 0.0F, -21.5F, 0.0F, 0.0F, 0.48F));

		PartDefinition feathers_r2 = body.addOrReplaceChild("feathers_r2", CubeListBuilder.create().texOffs(74, 156).addBox(0.0F, 0.0F, -3.5F, 0.0F, 6.0F, 14.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(11.5F, 0.0F, -21.5F, 0.0F, 0.0F, -0.48F));

		PartDefinition feathers_r3 = body.addOrReplaceChild("feathers_r3", CubeListBuilder.create().texOffs(150, 25).addBox(-11.5F, 0.0F, 0.0F, 23.0F, 6.0F, 0.0F, new CubeDeformation(0.01F)), PartPose.offsetAndRotation(0.0F, 0.0F, -23.0F, -0.48F, 0.0F, 0.0F));

		PartDefinition neck = body.addOrReplaceChild("neck", CubeListBuilder.create().texOffs(0, 114).addBox(-7.5F, -6.0F, -15.0F, 15.0F, 17.0F, 15.0F, new CubeDeformation(0.01F)), PartPose.offset(0.0F, -17.0F, -23.0F));

		PartDefinition feathers_r4 = neck.addOrReplaceChild("feathers_r4", CubeListBuilder.create().texOffs(150, 171).mirror().addBox(0.0F, 0.0F, -3.5F, 0.0F, 4.0F, 11.0F, new CubeDeformation(0.0F)).mirror(false), PartPose.offsetAndRotation(-7.5F, 11.0F, -12.5F, 0.0F, 0.0F, 0.48F));

		PartDefinition feathers_r5 = neck.addOrReplaceChild("feathers_r5", CubeListBuilder.create().texOffs(150, 171).addBox(0.0F, 0.0F, -3.5F, 0.0F, 4.0F, 11.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(7.5F, 11.0F, -12.5F, 0.0F, 0.0F, -0.48F));

		PartDefinition feathers_r6 = neck.addOrReplaceChild("feathers_r6", CubeListBuilder.create().texOffs(150, 31).addBox(-7.5F, 0.0F, 0.0F, 15.0F, 5.0F, 0.0F, new CubeDeformation(0.01F)), PartPose.offsetAndRotation(0.0F, 11.0F, -15.0F, -0.48F, 0.0F, 0.0F));

		PartDefinition head = neck.addOrReplaceChild("head", CubeListBuilder.create().texOffs(60, 114).addBox(-5.5F, -4.0F, -7.0F, 11.0F, 6.0F, 7.0F, new CubeDeformation(0.0F))
		.texOffs(28, 167).addBox(0.0F, -8.0F, -6.0F, 0.0F, 4.0F, 6.0F, new CubeDeformation(0.01F))
		.texOffs(120, 131).addBox(-8.5F, 2.0F, -9.0F, 17.0F, 5.0F, 11.0F, new CubeDeformation(0.0F))
		.texOffs(122, 147).addBox(-2.5F, -2.0F, -24.0F, 5.0F, 6.0F, 17.0F, new CubeDeformation(0.01F))
		.texOffs(166, 158).addBox(-4.5F, -2.0F, -31.0F, 9.0F, 6.0F, 7.0F, new CubeDeformation(0.01F)), PartPose.offset(0.0F, 1.0F, -15.0F));

		PartDefinition teeth_r1 = head.addOrReplaceChild("teeth_r1", CubeListBuilder.create().texOffs(60, 127).addBox(-4.5F, 0.0F, 0.0F, 9.0F, 2.0F, 0.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(0.0F, 4.0F, -31.0F, -0.48F, 0.0F, 0.0F));

		PartDefinition teeth_r2 = head.addOrReplaceChild("teeth_r2", CubeListBuilder.create().texOffs(172, 36).mirror().addBox(0.0F, 0.0F, -7.5F, 0.0F, 2.0F, 6.0F, new CubeDeformation(0.0F)).mirror(false), PartPose.offsetAndRotation(-4.5F, 4.0F, -23.5F, 0.0F, 0.0F, 0.48F));

		PartDefinition teeth_r3 = head.addOrReplaceChild("teeth_r3", CubeListBuilder.create().texOffs(172, 36).addBox(0.0F, 0.0F, -7.5F, 0.0F, 2.0F, 6.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(4.5F, 4.0F, -23.5F, 0.0F, 0.0F, -0.48F));

		PartDefinition teeth_r4 = head.addOrReplaceChild("teeth_r4", CubeListBuilder.create().texOffs(0, 167).mirror().addBox(0.0F, 0.0F, -7.5F, 0.0F, 2.0F, 14.0F, new CubeDeformation(0.0F)).mirror(false), PartPose.offsetAndRotation(-2.5F, 4.0F, -16.5F, 0.0F, 0.0F, 0.48F));

		PartDefinition teeth_r5 = head.addOrReplaceChild("teeth_r5", CubeListBuilder.create().texOffs(0, 167).addBox(0.0F, 0.0F, -7.5F, 0.0F, 2.0F, 14.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(2.5F, 4.0F, -16.5F, 0.0F, 0.0F, -0.48F));

		PartDefinition jaw = head.addOrReplaceChild("jaw", CubeListBuilder.create().texOffs(0, 149).addBox(-2.5F, 0.0F, -15.0F, 5.0F, 3.0F, 15.0F, new CubeDeformation(0.0F))
		.texOffs(168, 98).addBox(-4.5F, 0.0F, -22.0F, 9.0F, 3.0F, 7.0F, new CubeDeformation(0.0F)), PartPose.offset(0.0F, 4.0F, -9.0F));

		PartDefinition teeth_r6 = jaw.addOrReplaceChild("teeth_r6", CubeListBuilder.create().texOffs(126, 170).addBox(0.0F, -2.0F, -6.5F, 0.0F, 2.0F, 12.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(2.5F, 0.0F, -7.5F, 0.0F, 0.0F, 0.48F));

		PartDefinition teeth_r7 = jaw.addOrReplaceChild("teeth_r7", CubeListBuilder.create().texOffs(126, 170).mirror().addBox(0.0F, -2.0F, -6.5F, 0.0F, 2.0F, 12.0F, new CubeDeformation(0.0F)).mirror(false), PartPose.offsetAndRotation(-2.5F, 0.0F, -7.5F, 0.0F, 0.0F, -0.48F));

		PartDefinition teeth_r8 = jaw.addOrReplaceChild("teeth_r8", CubeListBuilder.create().texOffs(60, 129).addBox(-3.5F, -2.0F, 0.0F, 7.0F, 2.0F, 0.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(0.0F, 0.0F, -22.0F, 0.48F, 0.0F, 0.0F));

		PartDefinition teeth_r9 = jaw.addOrReplaceChild("teeth_r9", CubeListBuilder.create().texOffs(172, 44).addBox(0.0F, -2.0F, -3.5F, 0.0F, 2.0F, 6.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(4.5F, 0.0F, -18.5F, 0.0F, 0.0F, 0.48F));

		PartDefinition teeth_r10 = jaw.addOrReplaceChild("teeth_r10", CubeListBuilder.create().texOffs(172, 44).mirror().addBox(0.0F, -2.0F, -3.5F, 0.0F, 2.0F, 6.0F, new CubeDeformation(0.0F)).mirror(false), PartPose.offsetAndRotation(-4.5F, 0.0F, -18.5F, 0.0F, 0.0F, -0.48F));

		PartDefinition tail = body.addOrReplaceChild("tail", CubeListBuilder.create().texOffs(104, 98).addBox(-6.5F, -10.0F, 0.0F, 13.0F, 14.0F, 19.0F, new CubeDeformation(0.0F)), PartPose.offset(0.0F, -11.0F, 3.0F));

		PartDefinition feathers_r7 = tail.addOrReplaceChild("feathers_r7", CubeListBuilder.create().texOffs(40, 156).mirror().addBox(0.0F, 0.0F, -7.5F, 0.0F, 3.0F, 17.0F, new CubeDeformation(0.0F)).mirror(false), PartPose.offsetAndRotation(-6.5F, 4.0F, 9.5F, 0.0F, 0.0F, 0.4363F));

		PartDefinition feathers_r8 = tail.addOrReplaceChild("feathers_r8", CubeListBuilder.create().texOffs(40, 156).addBox(0.0F, 0.0F, -7.5F, 0.0F, 3.0F, 17.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(6.5F, 4.0F, 9.5F, 0.0F, 0.0F, -0.4363F));

		PartDefinition tail2 = tail.addOrReplaceChild("tail2", CubeListBuilder.create().texOffs(169, 124).addBox(4.5F, 1.0F, 23.0F, 0.0F, 2.0F, 5.0F, new CubeDeformation(0.0F))
		.texOffs(169, 124).mirror().addBox(-4.5F, 1.0F, 23.0F, 0.0F, 2.0F, 5.0F, new CubeDeformation(0.0F)).mirror(false)
		.texOffs(51, 194).addBox(-4.5F, 1.0F, 28.0F, 9.0F, 3.0F, 0.0F, new CubeDeformation(0.0F))
		.texOffs(98, 36).addBox(-4.5F, -3.0F, 0.0F, 9.0F, 4.0F, 28.0F, new CubeDeformation(0.0F))
		.texOffs(104, 71).addBox(-9.5F, 0.0F, 1.0F, 19.0F, 5.0F, 22.0F, new CubeDeformation(0.0F)), PartPose.offset(0.0F, -1.0F, 17.0F));

		PartDefinition leftwing = body.addOrReplaceChild("leftwing", CubeListBuilder.create().texOffs(60, 131).addBox(0.0F, -3.0F, -5.0F, 23.0F, 6.0F, 7.0F, new CubeDeformation(0.0F))
		.texOffs(0, 85).addBox(0.0F, -1.0F, 2.0F, 23.0F, 0.0F, 29.0F, new CubeDeformation(0.0F)), PartPose.offset(11.5F, -4.0F, -17.0F));

		PartDefinition leftwing2 = leftwing.addOrReplaceChild("leftwing2", CubeListBuilder.create().texOffs(60, 147).addBox(0.0F, -2.0F, -7.0F, 26.0F, 4.0F, 5.0F, new CubeDeformation(0.01F))
		.texOffs(0, 0).addBox(0.0F, 0.0F, -7.0F, 39.0F, 0.0F, 36.0F, new CubeDeformation(0.01F)), PartPose.offset(23.0F, -1.0F, 2.0F));

		PartDefinition rightwing = body.addOrReplaceChild("rightwing", CubeListBuilder.create().texOffs(60, 131).mirror().addBox(-23.0F, -3.0F, -5.0F, 23.0F, 6.0F, 7.0F, new CubeDeformation(0.0F)).mirror(false)
		.texOffs(0, 85).mirror().addBox(-23.0F, -1.0F, 2.0F, 23.0F, 0.0F, 29.0F, new CubeDeformation(0.0F)).mirror(false), PartPose.offset(-11.5F, -4.0F, -17.0F));

		PartDefinition rightwing2 = rightwing.addOrReplaceChild("rightwing2", CubeListBuilder.create().texOffs(60, 147).mirror().addBox(-26.0F, -2.0F, -7.0F, 26.0F, 4.0F, 5.0F, new CubeDeformation(0.01F)).mirror(false)
		.texOffs(0, 0).mirror().addBox(-39.0F, 0.0F, -7.0F, 39.0F, 0.0F, 36.0F, new CubeDeformation(0.01F)).mirror(false), PartPose.offset(-23.0F, -1.0F, 2.0F));

		PartDefinition leftleg = flycontrol.addOrReplaceChild("leftleg", CubeListBuilder.create().texOffs(150, 0).addBox(-2.5F, 0.0F, -4.0F, 7.0F, 17.0F, 8.0F, new CubeDeformation(0.0F)), PartPose.offset(4.0F, 29.0F, 5.0F));

		PartDefinition feather_r1 = leftleg.addOrReplaceChild("feather_r1", CubeListBuilder.create().texOffs(73, 37).addBox(0.0F, -5.5F, 0.0F, 0.0F, 11.0F, 7.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(4.5F, 8.5F, 4.0F, 0.0F, 0.4363F, 0.0F));

		PartDefinition leftfoot = leftleg.addOrReplaceChild("leftfoot", CubeListBuilder.create().texOffs(166, 147).addBox(-3.5F, 0.0F, -8.0F, 9.0F, 3.0F, 8.0F, new CubeDeformation(0.01F))
		.texOffs(168, 108).addBox(-0.5F, -2.0F, -10.0F, 3.0F, 5.0F, 10.0F, new CubeDeformation(0.0F))
		.texOffs(102, 156).addBox(-0.5F, -2.0F, -16.0F, 3.0F, 4.0F, 6.0F, new CubeDeformation(0.0F))
		.texOffs(94, 127).addBox(-0.5F, 2.0F, -16.0F, 3.0F, 1.0F, 2.0F, new CubeDeformation(0.0F)), PartPose.offset(0.0F, 14.0F, -1.0F));

		PartDefinition claw_r1 = leftfoot.addOrReplaceChild("claw_r1", CubeListBuilder.create().texOffs(96, 114).addBox(-0.5F, 0.0F, -3.0F, 1.0F, 0.0F, 3.0F, new CubeDeformation(0.0F))
		.texOffs(96, 114).addBox(5.5F, 0.0F, -3.0F, 1.0F, 0.0F, 3.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(-2.0F, 1.0F, -8.0F, 0.7418F, 0.0F, 0.0F));

		PartDefinition leftclaw = leftleg.addOrReplaceChild("leftclaw", CubeListBuilder.create().texOffs(60, 144).addBox(-1.5F, 2.0F, 3.0F, 3.0F, 1.0F, 2.0F, new CubeDeformation(0.0F))
		.texOffs(172, 52).addBox(-1.5F, 0.0F, 2.0F, 3.0F, 2.0F, 3.0F, new CubeDeformation(0.0F))
		.texOffs(40, 149).addBox(-2.5F, 0.0F, 0.0F, 5.0F, 3.0F, 2.0F, new CubeDeformation(0.01F)), PartPose.offset(0.0F, 14.0F, 4.0F));

		PartDefinition rightleg = flycontrol.addOrReplaceChild("rightleg", CubeListBuilder.create().texOffs(150, 0).mirror().addBox(-4.5F, 0.0F, -4.0F, 7.0F, 17.0F, 8.0F, new CubeDeformation(0.0F)).mirror(false), PartPose.offset(-4.0F, 29.0F, 5.0F));

		PartDefinition feather_r2 = rightleg.addOrReplaceChild("feather_r2", CubeListBuilder.create().texOffs(73, 37).mirror().addBox(0.0F, -5.5F, 0.0F, 0.0F, 11.0F, 7.0F, new CubeDeformation(0.0F)).mirror(false), PartPose.offsetAndRotation(-4.5F, 8.5F, 4.0F, 0.0F, -0.4363F, 0.0F));

		PartDefinition rightfoot = rightleg.addOrReplaceChild("rightfoot", CubeListBuilder.create().texOffs(166, 147).mirror().addBox(-5.5F, 0.0F, -8.0F, 9.0F, 3.0F, 8.0F, new CubeDeformation(0.01F)).mirror(false)
		.texOffs(168, 108).mirror().addBox(-2.5F, -2.0F, -10.0F, 3.0F, 5.0F, 10.0F, new CubeDeformation(0.0F)).mirror(false)
		.texOffs(102, 156).mirror().addBox(-2.5F, -2.0F, -16.0F, 3.0F, 4.0F, 6.0F, new CubeDeformation(0.0F)).mirror(false)
		.texOffs(94, 127).mirror().addBox(-2.5F, 2.0F, -16.0F, 3.0F, 1.0F, 2.0F, new CubeDeformation(0.0F)).mirror(false), PartPose.offset(0.0F, 14.0F, -1.0F));

		PartDefinition claw_r2 = rightfoot.addOrReplaceChild("claw_r2", CubeListBuilder.create().texOffs(96, 114).mirror().addBox(-0.5F, 0.0F, -3.0F, 1.0F, 0.0F, 3.0F, new CubeDeformation(0.0F)).mirror(false)
		.texOffs(96, 114).mirror().addBox(-6.5F, 0.0F, -3.0F, 1.0F, 0.0F, 3.0F, new CubeDeformation(0.0F)).mirror(false), PartPose.offsetAndRotation(2.0F, 1.0F, -8.0F, 0.7418F, 0.0F, 0.0F));

		PartDefinition rightclaw = rightleg.addOrReplaceChild("rightclaw", CubeListBuilder.create().texOffs(60, 144).mirror().addBox(-1.5F, 2.0F, 3.0F, 3.0F, 1.0F, 2.0F, new CubeDeformation(0.0F)).mirror(false)
		.texOffs(172, 52).mirror().addBox(-1.5F, 0.0F, 2.0F, 3.0F, 2.0F, 3.0F, new CubeDeformation(0.0F)).mirror(false)
		.texOffs(40, 149).mirror().addBox(-2.5F, 0.0F, 0.0F, 5.0F, 3.0F, 2.0F, new CubeDeformation(0.01F)).mirror(false), PartPose.offset(0.0F, 14.0F, 4.0F));

		return LayerDefinition.create(meshdefinition, 256, 256);
	}


	@Override
	public ModelPart root() {
		return this.root;
	}

	@Override
	public void setupAnim(GrumbleGullEntity entity, float limbSwing, float limbSwingAmount, float ageInTicks, float netHeadYaw, float headPitch) {
		this.root().getAllParts().forEach(ModelPart::resetPose);
		float partialTicks = ageInTicks - entity.tickCount;
		netHeadYaw = Mth.clamp(netHeadYaw, -25.0F, 25.0F) * ((float) Math.PI / 180F);
		headPitch = Mth.clamp(headPitch, -8.0F, 8.0F) * ((float) Math.PI / 180F);
		;
		if (this.young) {
			this.applyStatic(GenericPosesAnimation.BABY_TRANSFORM_WITH_NECK);
		}
		this.animateSmooth(entity.idleAnimationState, DawnDoveAnimation.IDLE, ageInTicks, partialTicks, 0.5f);
		this.animateSmooth(entity.swimIdleAnimationState, GrumbleGullAnimation.SWIM_IDLE, ageInTicks, partialTicks, 1f);

		this.animateSmooth(entity.sitAnimationState, DawnDoveAnimation.SIT, ageInTicks, partialTicks, 1f);
		this.animateSmooth(entity.danceAnimationState, DawnDoveAnimation.DANCE, ageInTicks, partialTicks, 1f);
		this.animateSmooth(entity.flyUpAnimationState, DawnDoveAnimation.FLY_UP, ageInTicks, partialTicks, this.young ? limbSwingAmount * 0.4f + 0.8f : limbSwingAmount * 0.25f + 0.6f);
		this.animateSmooth(entity.flyForwardAnimationState, DawnDoveAnimation.FLY_FORWARD, ageInTicks, partialTicks, 1);
		this.animateSmooth(entity.glideAnimationState, DawnDoveAnimation.GLIDE, ageInTicks, partialTicks, limbSwingAmount * 0.3f + 0.7f);
		this.animateSmooth(entity.napAnimationState, DawnDoveAnimation.SLEEP, ageInTicks, partialTicks, 1f);
		this.animateSmooth(entity.skimAnimationState, GrumbleGullAnimation.SKIM, ageInTicks, partialTicks, 1f);
		this.animate(entity.biteAnimationState, GrumbleGullAnimation.BITE, ageInTicks);
		if (entity.isFlying()) {
			float flyProgress = entity.getFlyProgress(partialTicks);


			this.flycontrol.xRot = entity.getFlightPitch(partialTicks) / 57.295776F * flyProgress * 0.75F;
			this.flycontrol.zRot = entity.getFlightRoll(partialTicks) / 57.295776F * flyProgress / 3;

		} else {
			if (entity.isInWater()) {
				this.animateWalk(GrumbleGullAnimation.SWIM, limbSwing, limbSwingAmount, 1.3f, 2.5f);
			} else {
				this.animateWalk(DawnDoveAnimation.WALK, limbSwing, limbSwingAmount, 1.5f, 2.5f);
			}
		}
		float tailYaw = entity.getTrailYaw(partialTicks);
		this.tail.yRot += Mth.lerp(0.3F, this.tail.yRot, tailYaw * 0.27F);
		this.tail2.yRot += Mth.lerp(0.3F, this.tail2.yRot, tailYaw * 0.23F);

		this.neck.yRot += netHeadYaw / 2;
		this.neck.xRot += headPitch / 2;
		this.head.yRot += netHeadYaw;
		this.head.xRot += headPitch;
	}
}