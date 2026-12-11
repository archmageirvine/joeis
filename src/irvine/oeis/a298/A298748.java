package irvine.oeis.a298;

import irvine.oeis.PrimeIndexFilter;

/**
 * A298748 Heinz numbers of aperiodic (relatively prime multiplicities) integer partitions with relatively prime parts.
 * @author Gregory Morse
 */
public class A298748 extends PrimeIndexFilter {

  /** Construct the sequence. */
  public A298748() {
    super(1, p -> p.gcd(0).isOne() && p.multiplicityGcd() == 1);
  }
}
