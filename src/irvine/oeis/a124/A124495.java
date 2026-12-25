package irvine.oeis.a124;

import irvine.math.function.Functions;
import irvine.math.z.Z;
import irvine.oeis.Sequence0;
import irvine.oeis.transform.InvertTransform;

/**
 * A124495 G.f.: A(x) = 1/[1-x - Sum_{n&gt;=1} A001147(n)*x^(2n) ] where A001147(n) = (2n)!/(n!*2^n) is the double factorials.
 * @author Gregory Morse
 */
public class A124495 extends InvertTransform {

  /** Construct the sequence. */
  public A124495() {
    super(0, new Sequence0() {
      private long mN = -1;

      @Override
      public Z next() {
        ++mN;
        return mN == 1 ? Z.ONE : mN == 0 || (mN & 1) == 1 ? Z.ZERO : Functions.MULTIFACTORIAL.z(2, mN - 1);
      }
    });
  }
}
