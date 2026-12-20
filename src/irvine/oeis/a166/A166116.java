package irvine.oeis.a166;

import irvine.math.z.Z;
import irvine.oeis.AbstractSequence;

/**
 * A166116 Cardinality of point system found by an explicit construction in 2^n dimensions.
 * @author Georg Fischer
 */
public class A166116 extends AbstractSequence {

  private int mN = 1;
  private Z mPower = Z.THREE;

  /** Construct the sequence. */
  public A166116() {
    super(2);
  }

  @Override
  public Z next() {
    // Horvath's extended Hamming code weight enumerator at 1/2.
    ++mN;
    mPower = mPower.square();
    return mPower.square().add(mPower.shiftLeft(mN).subtract(mPower).multiply2()).add(1).shiftRight(mN + 1);
  }
}
