package irvine.oeis.a338;

import irvine.oeis.PrimeIndexFilter;

/**
 * A338468 Odd squarefree numbers whose prime indices have no common divisor &gt; 1.
 * @author Gregory Morse
 */
public class A338468 extends PrimeIndexFilter {

  /** Construct the sequence. */
  public A338468() {
    super(1, p -> !p.containsOne() && p.length() == p.distinct() && p.gcd(0).isOne());
  }
}
