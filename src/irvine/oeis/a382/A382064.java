package irvine.oeis.a382;

import irvine.oeis.FilterSequence;
import irvine.oeis.a000.A000027;
import irvine.oeis.a005.A005361;
import irvine.oeis.a049.A049419;
import irvine.oeis.transform.RestrictedPrimeExponentSequence;

/**
 * A382064 Cubefull numbers whose number of coreful divisors is divisible by their number of exponential divisors.
 * @author Gregory Morse
 */
public class A382064 extends FilterSequence {

  private static final A005361 PRODUCT = new A005361();
  private static final A049419 EXPONENTIAL = new A049419();

  /** Construct the sequence. */
  public A382064() {
    super(1, new RestrictedPrimeExponentSequence(1, new A000027().skip(2)), n -> PRODUCT.a(n).mod(EXPONENTIAL.a(n)).isZero());
  }
}
