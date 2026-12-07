package irvine.oeis.a199;

import irvine.oeis.PrimeResidueRace;

/**
 * A199547 Primes p for which pi_{4,3}(p) &lt; pi_{4,1}(p), where pi_{m,a}(x) is the number of primes &lt;= x which are congruent to a (mod m).
 * @author Gregory Morse
 */
public class A199547 extends PrimeResidueRace {

  /** Construct the sequence. */
  public A199547() {
    super(4, new int[] {3}, new int[] {1}, d -> d < 0);
  }
}
