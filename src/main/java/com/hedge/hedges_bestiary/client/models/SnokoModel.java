package com.hedge.hedges_bestiary.client.models;
import com.hedge.hedges_bestiary.client.EntityLayers;
import com.hedge.hedges_bestiary.client.animations.SnokoAnimation;
import com.hedge.hedges_bestiary.entity.living.SnokoEntity;
import net.minecraft.client.model.geom.ModelLayerLocation;
import net.minecraft.client.model.geom.ModelPart;
import net.minecraft.client.model.geom.PartPose;
import net.minecraft.client.model.geom.builders.*;
import net.minecraft.util.Mth;

public class SnokoModel extends HBModel<SnokoEntity> {
	public static final ModelLayerLocation LAYER_LOCATION = EntityLayers.SNOKO_LAYER;
	private final ModelPart root;
	private final ModelPart head;
	private final ModelPart jaw;
	private final ModelPart tongue;
	private final ModelPart tongue2;
	private final ModelPart segment;
	private final ModelPart neck;
	private final ModelPart segment2;
	private final ModelPart segment3;
	private final ModelPart segment4;
	private final ModelPart segment5;
	private final ModelPart tail;
	private final ModelPart[] segmentParts;

	public SnokoModel(ModelPart root) {
		this.root = root.getChild("root");
		this.head = this.root.getChild("head");
		this.jaw = this.head.getChild("jaw");
		this.tongue = this.head.getChild("tongue");
		this.tongue2 = this.tongue.getChild("tongue2");
		this.segment = this.root.getChild("segment");
		this.neck = this.segment.getChild("neck");
		this.segment2 = this.segment.getChild("segment2");
		this.segment3 = this.segment2.getChild("segment3");
		this.segment4 = this.segment3.getChild("segment4");
		this.segment5 = this.segment4.getChild("segment5");
		this.tail = this.segment5.getChild("tail");
		this.segmentParts = new ModelPart[]{this.segment, this.segment2, this.segment3, this.segment4, this.segment5, this.tail};

	}

	public static LayerDefinition createBodyLayer() {
		MeshDefinition meshdefinition = new MeshDefinition();
		PartDefinition partdefinition = meshdefinition.getRoot();

		PartDefinition root = partdefinition.addOrReplaceChild("root", CubeListBuilder.create(), PartPose.offset(0.0F, 24.0F, 0.0F));

		PartDefinition head = root.addOrReplaceChild("head", CubeListBuilder.create().texOffs(0, 48).addBox(-14.5F, 0.0F, -39.0F, 29.0F, 3.0F, 39.0F, new CubeDeformation(0.0F))
				.texOffs(110, 148).addBox(10.5F, -2.0F, -37.0F, 0.0F, 2.0F, 26.0F, new CubeDeformation(0.0F))
				.texOffs(110, 148).mirror().addBox(-10.5F, -2.0F, -37.0F, 0.0F, 2.0F, 26.0F, new CubeDeformation(0.0F)).mirror(false)
				.texOffs(122, 185).addBox(-9.5F, -2.0F, -35.0F, 19.0F, 2.0F, 0.0F, new CubeDeformation(0.0F)), PartPose.offset(0.0F, -3.0F, 19.0F));

		PartDefinition jaw = head.addOrReplaceChild("jaw", CubeListBuilder.create().texOffs(90, 90).addBox(15.5F, 0.0F, -41.0F, 0.0F, 2.0F, 41.0F, new CubeDeformation(0.0F))
				.texOffs(90, 90).mirror().addBox(-15.5F, 0.0F, -41.0F, 0.0F, 2.0F, 41.0F, new CubeDeformation(0.0F)).mirror(false)
				.texOffs(136, 48).addBox(-15.5F, 0.0F, -41.0F, 31.0F, 2.0F, 0.0F, new CubeDeformation(0.0F))
				.texOffs(0, 0).addBox(-15.5F, -7.0F, -41.0F, 31.0F, 7.0F, 41.0F, new CubeDeformation(0.0F))
				.texOffs(136, 50).addBox(0.0F, -13.0F, -24.0F, 0.0F, 6.0F, 19.0F, new CubeDeformation(0.0F)), PartPose.offset(0.0F, 0.0F, 0.0F));

		PartDefinition cube_r1 = jaw.addOrReplaceChild("cube_r1", CubeListBuilder.create().texOffs(136, 75).mirror().addBox(0.0F, -5.0F, -5.0F, 0.0F, 5.0F, 10.0F, new CubeDeformation(0.0F)).mirror(false), PartPose.offsetAndRotation(-7.5F, -7.0F, -12.0F, 0.0F, 0.0F, -1.0036F));

		PartDefinition cube_r2 = jaw.addOrReplaceChild("cube_r2", CubeListBuilder.create().texOffs(136, 75).addBox(0.0F, -5.0F, -5.0F, 0.0F, 5.0F, 10.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(7.5F, -7.0F, -12.0F, 0.0F, 0.0F, 1.0036F));

		PartDefinition tongue = head.addOrReplaceChild("tongue", CubeListBuilder.create().texOffs(160, 96).addBox(-2.5F, 0.0F, -16.0F, 5.0F, 0.0F, 16.0F, new CubeDeformation(0.01F)), PartPose.offset(0.0F, -0.1F, -2.0F));

		PartDefinition tongue2 = tongue.addOrReplaceChild("tongue2", CubeListBuilder.create().texOffs(159, 115).addBox(-3.5F, 0.0F, -16.0F, 7.0F, 0.0F, 16.0F, new CubeDeformation(0.02F)), PartPose.offset(0.0F, 0.0F, -16.0F));

		PartDefinition segment = root.addOrReplaceChild("segment", CubeListBuilder.create(), PartPose.offset(0.0F, -7.0F, 19.0F));

		PartDefinition neck = segment.addOrReplaceChild("neck", CubeListBuilder.create().texOffs(0, 90).addBox(-12.5F, -9.0F, -20.0F, 25.0F, 16.0F, 20.0F, new CubeDeformation(0.01F)), PartPose.offset(0.0F, 0.0F, 20.0F));

		PartDefinition cube_r3 = neck.addOrReplaceChild("cube_r3", CubeListBuilder.create().texOffs(144, 20).mirror().addBox(0.0F, -5.0F, -3.0F, 0.0F, 5.0F, 13.0F, new CubeDeformation(0.0F)).mirror(false), PartPose.offsetAndRotation(-12.5F, -9.0F, -17.0F, 0.0F, 0.0F, -0.8727F));

		PartDefinition cube_r4 = neck.addOrReplaceChild("cube_r4", CubeListBuilder.create().texOffs(144, 20).addBox(0.0F, -5.0F, -3.0F, 0.0F, 5.0F, 13.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(12.5F, -9.0F, -17.0F, 0.0F, 0.0F, 0.8727F));

		PartDefinition segment2 = segment.addOrReplaceChild("segment2", CubeListBuilder.create().texOffs(0, 90).addBox(-12.5F, -9.0F, 0.0F, 25.0F, 16.0F, 20.0F, new CubeDeformation(0.0F)), PartPose.offset(0.0F, 0.0F, 20.0F));

		PartDefinition cube_r5 = segment2.addOrReplaceChild("cube_r5", CubeListBuilder.create().texOffs(144, 20).mirror().addBox(0.0F, -5.0F, -3.0F, 0.0F, 5.0F, 13.0F, new CubeDeformation(0.0F)).mirror(false), PartPose.offsetAndRotation(-12.5F, -9.0F, 3.0F, 0.0F, 0.0F, -0.8727F));

		PartDefinition cube_r6 = segment2.addOrReplaceChild("cube_r6", CubeListBuilder.create().texOffs(144, 20).addBox(0.0F, -5.0F, -3.0F, 0.0F, 5.0F, 13.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(12.5F, -9.0F, 3.0F, 0.0F, 0.0F, 0.8727F));

		PartDefinition segment3 = segment2.addOrReplaceChild("segment3", CubeListBuilder.create().texOffs(0, 90).addBox(-12.5F, -9.0F, 0.0F, 25.0F, 16.0F, 20.0F, new CubeDeformation(0.01F)), PartPose.offset(0.0F, 0.0F, 20.0F));

		PartDefinition cube_r7 = segment3.addOrReplaceChild("cube_r7", CubeListBuilder.create().texOffs(144, 20).mirror().addBox(0.0F, -5.0F, -3.0F, 0.0F, 5.0F, 13.0F, new CubeDeformation(0.0F)).mirror(false), PartPose.offsetAndRotation(-12.5F, -9.0F, 3.0F, 0.0F, 0.0F, -0.8727F));

		PartDefinition cube_r8 = segment3.addOrReplaceChild("cube_r8", CubeListBuilder.create().texOffs(144, 20).addBox(0.0F, -5.0F, -3.0F, 0.0F, 5.0F, 13.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(12.5F, -9.0F, 3.0F, 0.0F, 0.0F, 0.8727F));

		PartDefinition segment4 = segment3.addOrReplaceChild("segment4", CubeListBuilder.create().texOffs(0, 90).addBox(-12.5F, -9.0F, 0.0F, 25.0F, 16.0F, 20.0F, new CubeDeformation(0.0F)), PartPose.offset(0.0F, 0.0F, 20.0F));

		PartDefinition cube_r9 = segment4.addOrReplaceChild("cube_r9", CubeListBuilder.create().texOffs(144, 20).mirror().addBox(0.0F, -5.0F, -3.0F, 0.0F, 5.0F, 13.0F, new CubeDeformation(0.0F)).mirror(false), PartPose.offsetAndRotation(-12.5F, -9.0F, 3.0F, 0.0F, 0.0F, -0.8727F));

		PartDefinition cube_r10 = segment4.addOrReplaceChild("cube_r10", CubeListBuilder.create().texOffs(144, 20).addBox(0.0F, -5.0F, -3.0F, 0.0F, 5.0F, 13.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(12.5F, -9.0F, 3.0F, 0.0F, 0.0F, 0.8727F));

		PartDefinition segment5 = segment4.addOrReplaceChild("segment5", CubeListBuilder.create().texOffs(0, 90).addBox(-12.5F, -9.0F, 0.0F, 25.0F, 16.0F, 20.0F, new CubeDeformation(0.01F)), PartPose.offset(0.0F, 0.0F, 20.0F));

		PartDefinition cube_r11 = segment5.addOrReplaceChild("cube_r11", CubeListBuilder.create().texOffs(144, 20).mirror().addBox(0.0F, -5.0F, -3.0F, 0.0F, 5.0F, 13.0F, new CubeDeformation(0.01F)).mirror(false), PartPose.offsetAndRotation(-12.5F, -9.0F, 3.0F, 0.0F, 0.0F, -0.8727F));

		PartDefinition cube_r12 = segment5.addOrReplaceChild("cube_r12", CubeListBuilder.create().texOffs(144, 20).addBox(0.0F, -5.0F, -3.0F, 0.0F, 5.0F, 13.0F, new CubeDeformation(0.01F)), PartPose.offsetAndRotation(12.5F, -9.0F, 3.0F, 0.0F, 0.0F, 0.8727F));

		PartDefinition tail = segment5.addOrReplaceChild("tail", CubeListBuilder.create().texOffs(0, 126).addBox(-7.5F, -4.0F, 0.0F, 15.0F, 8.0F, 26.0F, new CubeDeformation(0.0F))
				.texOffs(144, 0).addBox(0.0F, -11.0F, 13.0F, 0.0F, 7.0F, 13.0F, new CubeDeformation(0.01F)), PartPose.offset(0.0F, 3.0F, 20.0F));

		return LayerDefinition.create(meshdefinition, 256, 256);
	}



	@Override
	public ModelPart root() {
		return this.root;
	}

	@Override
	public void setupAnim(SnokoEntity entity, float limbSwing, float limbSwingAmount, float ageInTicks, float netHeadYaw, float headPitch) {
		this.root().getAllParts().forEach(ModelPart::resetPose);
		float partialTicks = ageInTicks - entity.tickCount;
		headPitch = Mth.clamp(headPitch, -4.0F, 4.0F) * Mth.DEG_TO_RAD;
		netHeadYaw = Mth.clamp(netHeadYaw, -8.0F, 8.0F) * Mth.DEG_TO_RAD;

		this.animateSmooth(entity.idleAnimationState, SnokoAnimation.WALK, ageInTicks, partialTicks, entity.isInFluidType() ? limbSwingAmount + 0.25f: limbSwingAmount);
		this.animateSmooth(entity.tongueFlickAnimationState, SnokoAnimation.TONGUE_FLICK, ageInTicks, partialTicks, 1.0f);
		this.animate(entity.biteAnimationState, SnokoAnimation.BITE, ageInTicks);
		this.animateSmooth(entity.airAnimationState, SnokoAnimation.AIR, ageInTicks, partialTicks, 1.0f);
		this.animateSmooth(entity.buriedAnimationState, SnokoAnimation.BURIED, ageInTicks, partialTicks, 1.0f);
		this.head.xRot += headPitch;
		this.head.yRot += netHeadYaw;
		this.root.xRot += entity.getPitch(partialTicks) * Mth.DEG_TO_RAD;
		for (int i = 0; i < this.segmentParts.length; i++) {
			this.segmentParts[i].yRot += entity.segmentHelper.getYawAtIndex(i, partialTicks) * 0.25F;
			this.segmentParts[i].xRot += entity.segmentHelper.getPitchAtIndex(i, partialTicks) * 0.15F;
		}
	}
}