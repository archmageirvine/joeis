package irvine.oeis.a346;

import irvine.math.z.Z;
import irvine.oeis.a000.A000040;
import irvine.oeis.a000.A000566;

/**
 * A346494 Heptagonal numbers (A000566) with prime indices (A000040).
 * @author Gregory Morse
 */
public class A346494 extends A000566 {

  private final A000040 mPrimes = new A000040();

  /** Construct the sequence. */
  public A346494() {
    super(1);
  }

  @Override
  public Z next() {
    mN = mPrimes.next().subtract(1);
    return super.next();
  }
}
