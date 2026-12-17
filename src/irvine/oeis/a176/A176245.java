package irvine.oeis.a176;

import irvine.oeis.a174.A174881;
import irvine.oeis.prime.PrimeSubsequence;
import irvine.oeis.transform.SimpleTransformSequence;

/**
 * A176245 Primes of the form A174881(k)+1.
 * @author Georg Fischer
 */
public class A176245 extends PrimeSubsequence {

  /** Construct the sequence. */
  public A176245() {
    super(new SimpleTransformSequence(new A174881(), k -> k.add(1)));
  }
}
