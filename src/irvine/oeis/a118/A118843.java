package irvine.oeis.a118;

import irvine.oeis.a001.A001673;
import irvine.oeis.prime.PrimeSubsequence;

/**
 * A118843 Primes of the form ceiling(Pi^k).
 * @author Georg Fischer
 */
public class A118843 extends PrimeSubsequence {

  /** Construct the sequence. */
  public A118843() {
    super(new A001673());
  }
}
