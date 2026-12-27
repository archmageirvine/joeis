package irvine.oeis.a084;

import irvine.math.z.Z;
import irvine.oeis.Sequence1;

/**
 * A084588 Least positive integers, all distinct, that satisfy Sum_{n&gt;0} 1/a(n)^z = 0, where z is the first nontrivial zero of the Riemann zeta function: z = (1/2 + i*y) with y=14.13472514173469379045...
 * @author Gregory Morse
 */
public class A084588 extends Sequence1 {

  private final double mY;
  private long mN = 0;
  private double mRe = 1;
  private double mIm = 0;
  private double mError = 0;

  protected A084588(final double y) {
    mY = y;
  }

  /** Construct the sequence. */
  public A084588() {
    this(14.13472514173469379045);
  }

  @Override
  public Z next() {
    if (mN == 0) {
      ++mN;
      return Z.ONE;
    }
    while (true) {
      final double r = 1 / Math.sqrt(++mN);
      final double t = mY * Math.log(mN);
      final double x = Math.cos(t);
      final double y = Math.sin(t);
      // Compare squared moduli after cancelling the old norm and dividing
      // by 2r. The input ordinate is known to one ulp. Bound the phase
      // and rounding errors, and stop if a comparison is undecidable.
      final double err = 16 * (Math.ulp(t) + Math.ulp(1.0));
      final double delta = mRe * x + mIm * y + r / 2;
      if (Math.abs(delta) <= 2 * mError + 4 * err) {
        throw new ArithmeticException("Insufficient precision");
      }
      if (delta < 0) {
        mRe += r * x;
        mIm += r * y;
        mError += r * err + 8 * Math.ulp(1.0);
        return Z.valueOf(mN);
      }
    }
  }
}
