package irvine.oeis.a165;

import irvine.math.z.Z;
import irvine.oeis.AbstractSequence;
import irvine.oeis.Sequence;
import irvine.oeis.a000.A000048;
import irvine.oeis.a001.A001037;

/**
 * A165921 Number of 6-elements orbits of S3 action on irreducible polynomials of degree n &gt; 1 over GF(2).
 * @author Gregory Morse
 */
public class A165921 extends AbstractSequence {
  private final A001037 mIrreducibles = new A001037();
  private final Sequence mTriples = new A000048().skip(2);
  private final A165920 mPairs = new A165920();
  private int mN = 1;

  /** Construct the sequence. */
  public A165921() {
    super(2);
  }

  @Override
  public Z next() {
    if (++mN == 2) {
      return Z.ZERO; // The unique quadratic is invariant under the whole group.
    }
    Z count = mIrreducibles.a(mN);
    if ((mN & 1) == 0) {
      count = count.subtract(mTriples.next().multiply(3));
    }
    if (mN % 3 == 0) {
      count = count.subtract(mPairs.next().multiply2());
    }
    return count.divide(6);
  }
}
