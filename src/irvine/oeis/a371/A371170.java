package irvine.oeis.a371;

import irvine.math.function.Functions;
import irvine.oeis.FilterPositionSequence;
import irvine.oeis.a370.A370820;

/**
 * A371170 Positive integers with at most as many prime factors (A001222) as distinct divisors of prime indices (A370820).
 * @author Gregory Morse
 */
public class A371170 extends FilterPositionSequence {

  /** Construct the sequence. */
  public A371170() {
    super(1, 1, new A370820(), (n, v) -> Functions.BIG_OMEGA.l(n) <= v.longValueExact());
  }
}
