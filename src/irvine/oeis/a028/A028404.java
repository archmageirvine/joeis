package irvine.oeis.a028;

import irvine.math.group.AffineGroupCycleIndex;
import irvine.math.polynomial.CycleIndex;
import irvine.math.z.Z;
import irvine.oeis.AbstractSequence;

/**
 * A028404 Number of types of Boolean functions of n variables under a certain group.
 * @author Gregory Morse
 */
public class A028404 extends AbstractSequence {

  private final boolean mAffine;
  private final boolean mComplement;
  private int mN;

  protected A028404(final int offset, final boolean affine, final boolean complement) {
    super(offset);
    mN = offset - 1;
    mAffine = affine;
    mComplement = complement;
  }

  /** Construct the sequence. */
  public A028404() {
    this(1, true, true);
  }

  @Override
  public Z next() {
    final CycleIndex index = AffineGroupCycleIndex.stabilizer(++mN, mAffine);
    // Complementing the output allows alternating colors on even cycles only.
    return mComplement ? index.apply(1).add(index.apply(0, 1)).divide(2).toZ() : index.apply(1).toZ();
  }
}
