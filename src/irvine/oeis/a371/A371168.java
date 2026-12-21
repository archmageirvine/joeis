package irvine.oeis.a371;

import irvine.math.function.Functions;
import irvine.oeis.FilterPositionSequence;
import irvine.oeis.a370.A370820;

/**
 * A371168 Positive integers with fewer prime factors (A001222) than distinct divisors of prime indices (A370820).
 * @author Gregory Morse
 */
public class A371168 extends FilterPositionSequence {

  /** Construct the sequence. */
  public A371168() {
    super(1, 1, new A370820(), (n, v) -> Functions.BIG_OMEGA.l(n) < v.longValueExact());
  }
}
