package irvine.oeis.a371;

import irvine.math.function.Functions;
import irvine.oeis.FilterPositionSequence;
import irvine.oeis.a370.A370820;

/**
 * A371179 Positive integers with fewer distinct prime factors (A001221) than distinct divisors of prime indices (A370820).
 * @author Gregory Morse
 */
public class A371179 extends FilterPositionSequence {

  /** Construct the sequence. */
  public A371179() {
    super(1, 1, new A370820(), (n, v) -> Functions.OMEGA.l(n) < v.longValueExact());
  }
}
