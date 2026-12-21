package irvine.oeis.a370;

import irvine.math.function.Functions;
import irvine.oeis.FilterPositionSequence;

/**
 * A370802 Positive integers with as many prime factors (A001222) as distinct divisors of prime indices (A370820).
 * @author Gregory Morse
 */
public class A370802 extends FilterPositionSequence {

  /** Construct the sequence. */
  public A370802() {
    super(1, 1, new A370820(), (n, v) -> Functions.BIG_OMEGA.l(n) == v.longValueExact());
  }
}
