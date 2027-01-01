package irvine.oeis.a347;

import irvine.math.z.Z;
import irvine.oeis.a047.A047920;
import irvine.oeis.triangle.TriangleAntidiagonalSumSequence;

/**
 * A347497 Alternating antidiagonal sums of A047920.
 * @author Gregory Morse
 */
public class A347497 extends TriangleAntidiagonalSumSequence {

  private static class SignedRows extends A047920 {
    private int mN;
    private int mK;

    @Override
    public Z next() {
      if (mK > mN) {
        ++mN;
        mK = 0;
      }
      final Z v = super.next();
      return (mK++ & 1) == 0 ? v : v.negate();
    }
  }

  /** Construct the sequence. */
  public A347497() {
    super(0, new SignedRows());
  }
}
