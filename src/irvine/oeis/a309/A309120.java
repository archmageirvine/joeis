package irvine.oeis.a309;

import irvine.math.predicate.Predicates;
import irvine.oeis.LeastLambdaSequence;

/**
 * A309120 a(n) is the least k &gt; 1 such that n*k is adjacent to a prime.
 * @author Gregory Morse
 */
public class A309120 extends LeastLambdaSequence {

  /** Construct the sequence. */
  public A309120() {
    super(1, (n, k) -> Predicates.PRIME.is((long) n * k - 1) || Predicates.PRIME.is((long) n * k + 1), 2, (n, k) -> 2);
  }
}
