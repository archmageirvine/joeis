package irvine.oeis.a302;

import irvine.oeis.PrimeIndexFilter;

/**
 * A302697 Odd numbers whose prime indices are relatively prime. Heinz numbers of integer partitions with no 1's and with relatively prime parts.
 * @author Gregory Morse
 */
public class A302697 extends PrimeIndexFilter {

  /** Construct the sequence. */
  public A302697() {
    super(1, p -> !p.containsOne() && p.gcd(0).isOne());
  }
}
