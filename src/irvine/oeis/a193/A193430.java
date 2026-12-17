package irvine.oeis.a193;

import irvine.oeis.a055.A055462;
import irvine.oeis.prime.PrimeSubsequence;
import irvine.oeis.transform.SimpleTransformSequence;

/**
 * A193430 Primes p such that p+1 is in A055462.
 * @author Georg Fischer
 */
public class A193430 extends PrimeSubsequence {

  /** Construct the sequence. */
  public A193430() {
    super(new SimpleTransformSequence(new A055462(), k -> k.subtract(1)));
  }
}
