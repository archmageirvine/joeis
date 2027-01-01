package irvine.oeis.a394;

import irvine.math.function.Functions;
import irvine.math.predicate.Predicates;
import irvine.math.z.Z;
import irvine.oeis.LambdaSequence;

/**
 * A394500 Ways to represent n = k + p where p is prime and k &gt; 0 is not squarefree.
 * @author Gregory Morse
 */
public class A394500 extends LambdaSequence {

  /** Construct the sequence. */
  public A394500() {
    super(1, n -> {
      long count = 0;
      for (long p = 2; p < n; p = Functions.NEXT_PRIME.l(p)) {
        if (!Predicates.SQUARE_FREE.is(n - p)) {
          ++count;
        }
      }
      return Z.valueOf(count);
    });
  }
}
