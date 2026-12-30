package irvine.oeis.a007;

import irvine.factor.factor.Jaguar;
import irvine.math.function.Functions;
import irvine.math.z.Z;
import irvine.oeis.Sequence1;

/**
 * A007230 Number of free subsets of multiplicative group of GF(2^n).
 * @author Gregory Morse
 */
public class A007230 extends Sequence1 {

  private final int mQ;
  private Z mPower = Z.ONE;

  protected A007230(final int q) {
    mQ = q;
  }

  /** Construct the sequence. */
  public A007230() {
    this(2);
  }

  private static Z cycles(final Z n) {
    Z sum = Z.ZERO;
    for (final Z d : Jaguar.factor(n).divisors()) {
      if (!d.isOne()) {
        // The phi(d) elements of order d lie in cycles of length ord_d(2).
        final Z phi = Functions.PHI.z(d);
        Z len = phi;
        for (final Z p : Jaguar.factor(phi).toZArray()) {
          while (len.mod(p).isZero() && Z.TWO.modPow(len.divide(p), d).isOne()) {
            len = len.divide(p);
          }
        }
        sum = sum.add(phi.divide(len).multiply(len.divide2()));
      }
    }
    return sum;
  }

  @Override
  public Z next() {
    mPower = mPower.multiply(mQ);
    Z n = mPower.subtract(1);
    Z sum = Z.ZERO;
    // Squaring doubles exponents. Select all odd exponents and remove
    // their doubles, leaving the multiples of four if 4 divides n.
    while (n.isEven()) {
      sum = sum.add(n.divide2());
      if (n.testBit(1)) {
        return sum;
      }
      n = n.shiftRight(2);
    }
    return sum.add(cycles(n));
  }
}
