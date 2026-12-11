package irvine.oeis.a302;

import irvine.oeis.PrimeIndexFilter;

/**
 * A302796 Squarefree numbers whose prime indices are relatively prime. Nonprime Heinz numbers of strict integer partitions with relatively prime parts.
 * @author Gregory Morse
 */
public class A302796 extends PrimeIndexFilter {

  /** Construct the sequence. */
  public A302796() {
    super(1, p -> p.length() == p.distinct() && (p.length() == 0 || p.gcd(0).isOne()));
  }
}
