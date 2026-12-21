package irvine.oeis.a371;

import irvine.math.function.Functions;
import irvine.oeis.FilterPositionSequence;
import irvine.oeis.a370.A370820;

/**
 * A371167 Positive integers with more divisors (A000005) than distinct divisors of prime indices (A370820).
 * @author Gregory Morse
 */
public class A371167 extends FilterPositionSequence {

  /** Construct the sequence. */
  public A371167() {
    super(1, 1, new A370820(), (n, v) -> Functions.SIGMA0.l(n) > v.longValueExact());
  }
}
