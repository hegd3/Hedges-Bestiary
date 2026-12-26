package com.hedge.hedges_bestiary.client.models;// Made with Blockbench 5.2.4
// Exported for Minecraft version 1.17 or later with Mojang mappings
// Paste this class into your mod and generate all required imports


import com.hedge.hedges_bestiary.client.EntityLayers;
import com.hedge.hedges_bestiary.client.animations.FormibosAnimation;
import com.hedge.hedges_bestiary.entity.living.FormibosEntity;
import net.minecraft.client.model.geom.ModelLayerLocation;
import net.minecraft.client.model.geom.ModelPart;
import net.minecraft.client.model.geom.PartPose;
import net.minecraft.client.model.geom.builders.*;
import net.minecraft.util.Mth;

public class FormibosModel extends HBModel<FormibosEntity> {
	// This layer location should be baked with EntityRendererProvider.Context in the entity renderer and passed into this model's constructor
	public static final ModelLayerLocation LAYER_LOCATION = EntityLayers.FORMIBOS_LAYER;
	private final ModelPart root;
	private final ModelPart body;
	private final ModelPart head;
	private final ModelPart rightantenna;
	private final ModelPart leftantenna;
	private final ModelPart leftmandible;
	private final ModelPart rightmandible;
	private final ModelPart tail;
	private final ModelPart leftleg;
	private final ModelPart rightleg;
	private final ModelPart leftleg2;
	private final ModelPart rightleg2;
	private final ModelPart leftleg3;
	private final ModelPart rightleg3;

	public FormibosModel(ModelPart root) {
		this.root = root.getChild("root");
		this.body = this.root.getChild("body");
		this.head = this.body.getChild("head");
		this.rightantenna = this.head.getChild("rightantenna");
		this.leftantenna = this.head.getChild("leftantenna");
		this.leftmandible = this.head.getChild("leftmandible");
		this.rightmandible = this.head.getChild("rightmandible");
		this.tail = this.body.getChild("tail");
		this.leftleg = this.root.getChild("leftleg");
		this.rightleg = this.root.getChild("rightleg");
		this.leftleg2 = this.root.getChild("leftleg2");
		this.rightleg2 = this.root.getChild("rightleg2");
		this.leftleg3 = this.root.getChild("leftleg3");
		this.rightleg3 = this.root.getChild("rightleg3");
	}

	public static LayerDefinition createBodyLayer() {
		MeshDefinition meshdefinition = new MeshDefinition();
		PartDefinition partdefinition = meshdefinition.getRoot();

		PartDefinition root = partdefinition.addOrReplaceChild("root", CubeListBuilder.create(), PartPose.offset(0.0F, 24.0F, 0.0F));

		PartDefinition body = root.addOrReplaceChild("body", CubeListBuilder.create().texOffs(0, 0).addBox(-17.5F, -33.0F, -16.0F, 35.0F, 33.0F, 36.0F, new CubeDeformation(0.0F)), PartPose.offset(0.0F, -14.0F, 0.0F));

		PartDefinition head = body.addOrReplaceChild("head", CubeListBuilder.create().texOffs(0, 128).addBox(-13.5F, -14.5F, -12.0F, 27.0F, 23.0F, 12.0F, new CubeDeformation(0.02F))
		.texOffs(132, 140).addBox(13.5F, 4.5F, -6.0F, 4.0F, 4.0F, 4.0F, new CubeDeformation(0.02F))
		.texOffs(132, 140).addBox(13.5F, -1.5F, -6.0F, 4.0F, 4.0F, 4.0F, new CubeDeformation(0.02F))
		.texOffs(132, 140).mirror().addBox(-17.5F, 4.5F, -6.0F, 4.0F, 4.0F, 4.0F, new CubeDeformation(0.02F)).mirror(false)
		.texOffs(132, 140).mirror().addBox(-17.5F, -1.5F, -6.0F, 4.0F, 4.0F, 4.0F, new CubeDeformation(0.02F)).mirror(false), PartPose.offset(0.0F, -11.5F, -16.0F));

		PartDefinition rightantenna = head.addOrReplaceChild("rightantenna", CubeListBuilder.create().texOffs(43, 178).addBox(-6.0114F, -0.5F, -0.2615F, 7.0F, 6.0F, 0.0F, new CubeDeformation(0.02F)), PartPose.offsetAndRotation(-13.5F, -4.0F, -8.0F, 0.0F, -0.0873F, 0.0F));

		PartDefinition leftantenna = head.addOrReplaceChild("leftantenna", CubeListBuilder.create().texOffs(43, 178).mirror().addBox(-0.9886F, -0.5F, -0.2615F, 7.0F, 6.0F, 0.0F, new CubeDeformation(0.02F)).mirror(false), PartPose.offsetAndRotation(13.5F, -4.0F, -8.0F, 0.0F, 0.0873F, 0.0F));

		PartDefinition leftmandible = head.addOrReplaceChild("leftmandible", CubeListBuilder.create().texOffs(6, 105).addBox(0.0F, 0.0F, -3.5F, 7.0F, 16.0F, 7.0F, new CubeDeformation(0.0F))
		.texOffs(142, 35).addBox(-2.0F, 4.0F, -3.5F, 2.0F, 12.0F, 0.0F, new CubeDeformation(0.0F)), PartPose.offset(2.5F, 8.5F, -8.5F));

		PartDefinition rightmandible = head.addOrReplaceChild("rightmandible", CubeListBuilder.create().texOffs(6, 105).mirror().addBox(-7.0F, 0.0F, -3.5F, 7.0F, 16.0F, 7.0F, new CubeDeformation(0.0F)).mirror(false)
		.texOffs(142, 35).mirror().addBox(0.0F, 4.0F, -3.5F, 2.0F, 12.0F, 0.0F, new CubeDeformation(0.0F)).mirror(false), PartPose.offset(-2.5F, 8.5F, -8.5F));

		PartDefinition tail = body.addOrReplaceChild("tail", CubeListBuilder.create().texOffs(96, 98).addBox(-8.5F, -12.5F, -1.0F, 17.0F, 21.0F, 21.0F, new CubeDeformation(0.0F)), PartPose.offset(0.0F, -16.5F, 21.0F));

		PartDefinition cube_r1 = tail.addOrReplaceChild("cube_r1", CubeListBuilder.create().texOffs(106, 140).mirror().addBox(0.0F, -5.0F, -6.5F, 0.0F, 5.0F, 13.0F, new CubeDeformation(0.0F)).mirror(false), PartPose.offsetAndRotation(-8.5F, -12.5F, 9.5F, 0.0F, 0.0F, -0.5236F));

		PartDefinition cube_r2 = tail.addOrReplaceChild("cube_r2", CubeListBuilder.create().texOffs(106, 140).addBox(0.0F, -5.0F, -6.5F, 0.0F, 5.0F, 13.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(8.5F, -12.5F, 9.5F, 0.0F, 0.0F, 0.5236F));

		PartDefinition leftleg = root.addOrReplaceChild("leftleg", CubeListBuilder.create().texOffs(100, 69).addBox(-5.0F, 0.0F, -5.0F, 10.0F, 19.0F, 10.0F, new CubeDeformation(0.01F))
		.texOffs(142, 9).addBox(5.0F, 16.0F, -4.0F, 3.0F, 3.0F, 4.0F, new CubeDeformation(0.01F))
		.texOffs(142, 9).addBox(5.0F, 16.0F, 1.0F, 3.0F, 3.0F, 4.0F, new CubeDeformation(0.01F))
		.texOffs(142, 23).addBox(1.0F, 16.0F, -8.0F, 3.0F, 3.0F, 3.0F, new CubeDeformation(0.01F)), PartPose.offset(13.5F, -19.0F, -12.0F));

		PartDefinition rightleg = root.addOrReplaceChild("rightleg", CubeListBuilder.create().texOffs(100, 69).mirror().addBox(-5.0F, 0.0F, -5.0F, 10.0F, 19.0F, 10.0F, new CubeDeformation(0.01F)).mirror(false)
		.texOffs(142, 9).mirror().addBox(-8.0F, 16.0F, -4.0F, 3.0F, 3.0F, 4.0F, new CubeDeformation(0.01F)).mirror(false)
		.texOffs(142, 9).mirror().addBox(-8.0F, 16.0F, 1.0F, 3.0F, 3.0F, 4.0F, new CubeDeformation(0.01F)).mirror(false)
		.texOffs(142, 23).mirror().addBox(-4.0F, 16.0F, -8.0F, 3.0F, 3.0F, 3.0F, new CubeDeformation(0.01F)).mirror(false), PartPose.offset(-13.5F, -19.0F, -12.0F));

		PartDefinition leftleg2 = root.addOrReplaceChild("leftleg2", CubeListBuilder.create().texOffs(100, 69).addBox(-5.0F, 0.0F, -5.0F, 10.0F, 19.0F, 10.0F, new CubeDeformation(0.01F))
		.texOffs(142, 9).addBox(5.0F, 16.0F, -4.0F, 3.0F, 3.0F, 4.0F, new CubeDeformation(0.01F))
		.texOffs(142, 9).addBox(5.0F, 16.0F, 1.0F, 3.0F, 3.0F, 4.0F, new CubeDeformation(0.01F))
		.texOffs(142, 23).addBox(1.0F, 16.0F, -8.0F, 3.0F, 3.0F, 3.0F, new CubeDeformation(0.01F)), PartPose.offset(15.5F, -19.0F, 3.0F));

		PartDefinition rightleg2 = root.addOrReplaceChild("rightleg2", CubeListBuilder.create().texOffs(100, 69).mirror().addBox(-5.0F, 0.0F, -5.0F, 10.0F, 19.0F, 10.0F, new CubeDeformation(0.01F)).mirror(false)
		.texOffs(142, 9).mirror().addBox(-8.0F, 16.0F, -4.0F, 3.0F, 3.0F, 4.0F, new CubeDeformation(0.01F)).mirror(false)
		.texOffs(142, 9).mirror().addBox(-8.0F, 16.0F, 1.0F, 3.0F, 3.0F, 4.0F, new CubeDeformation(0.01F)).mirror(false)
		.texOffs(142, 23).mirror().addBox(-4.0F, 16.0F, -8.0F, 3.0F, 3.0F, 3.0F, new CubeDeformation(0.01F)).mirror(false), PartPose.offset(-15.5F, -19.0F, 3.0F));

		PartDefinition leftleg3 = root.addOrReplaceChild("leftleg3", CubeListBuilder.create().texOffs(142, 16).addBox(5.0F, 16.0F, 0.0F, 3.0F, 3.0F, 4.0F, new CubeDeformation(0.01F))
		.texOffs(142, 16).addBox(5.0F, 16.0F, -5.0F, 3.0F, 3.0F, 4.0F, new CubeDeformation(0.01F))
		.texOffs(142, 29).addBox(1.0F, 16.0F, 5.0F, 3.0F, 3.0F, 3.0F, new CubeDeformation(0.01F))
		.texOffs(140, 69).addBox(-5.0F, 0.0F, -5.0F, 10.0F, 19.0F, 10.0F, new CubeDeformation(0.01F)), PartPose.offset(13.5F, -19.0F, 19.0F));

		PartDefinition rightleg3 = root.addOrReplaceChild("rightleg3", CubeListBuilder.create().texOffs(142, 16).mirror().addBox(-8.0F, 16.0F, 0.0F, 3.0F, 3.0F, 4.0F, new CubeDeformation(0.01F)).mirror(false)
		.texOffs(142, 16).mirror().addBox(-8.0F, 16.0F, -5.0F, 3.0F, 3.0F, 4.0F, new CubeDeformation(0.01F)).mirror(false)
		.texOffs(142, 29).mirror().addBox(-4.0F, 16.0F, 5.0F, 3.0F, 3.0F, 3.0F, new CubeDeformation(0.01F)).mirror(false)
		.texOffs(140, 69).mirror().addBox(-5.0F, 0.0F, -5.0F, 10.0F, 19.0F, 10.0F, new CubeDeformation(0.01F)).mirror(false), PartPose.offset(-13.5F, -19.0F, 19.0F));

		return LayerDefinition.create(meshdefinition, 256, 256);
	}

	@Override
	public ModelPart root() {
		return this.root;
	}

	@Override
	public void setupAnim(FormibosEntity entity, float limbSwing, float limbSwingAmount, float ageInTicks, float netHeadYaw, float headPitch) {
		this.root().getAllParts().forEach(ModelPart::resetPose);
		float partialTicks = ageInTicks - entity.tickCount;
		netHeadYaw = Mth.clamp(netHeadYaw, -25.0F, 25.0F) * ((float) Math.PI / 180F);
		headPitch = Mth.clamp(headPitch, -8.0F, 8.0F) * ((float) Math.PI / 180F);
		this.animateSmooth(entity.idleAnimationState, FormibosAnimation.IDLE, ageInTicks, partialTicks, 0.5f);
		this.animateSmooth(entity.sitAnimationState, FormibosAnimation.SIT, ageInTicks, partialTicks, 1f);
		if (entity.getAnimState() != 7) {
			this.animateWalk(FormibosAnimation.WALK, limbSwing, limbSwingAmount, 1.5f, 2.5f);
		}

		this.animate(entity.biteAnimationState, FormibosAnimation.BITE, ageInTicks);
		this.animate(entity.headButtAnimationState, FormibosAnimation.HEADBUTT, ageInTicks);
		this.animate(entity.goadAnimationState, FormibosAnimation.GOAD, ageInTicks);
		this.animateSmooth(entity.guardAnimationState, FormibosAnimation.GUARD, ageInTicks, partialTicks, 1f);

		this.animate(entity.enrageAnimationState, FormibosAnimation.ENRAGE, ageInTicks);
		this.animateSmooth(entity.chargeStartupAnimationState, FormibosAnimation.CHARGE_STARTUP, ageInTicks, partialTicks, 1f);
		this.animateSmooth(entity.chargeAnimationState, FormibosAnimation.CHARGE, ageInTicks, partialTicks, 1f + limbSwingAmount / 2);

		this.head.yRot += netHeadYaw;
		this.head.xRot += headPitch;
	}
}