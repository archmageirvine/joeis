package irvine.oeis.a308;

import irvine.math.predicate.Predicates;
import irvine.math.z.Z;
import irvine.oeis.LambdaSequence;

/**
 * A308657 Smallest number that is nontrivially palindromic in n consecutive number bases.
 * @author Georg Fischer
 */
public class A308657 extends LambdaSequence {

  /** Construct the sequence. */
  public A308657() {
    super(1, n -> {
      for (long k = 3; ; ++k) {
        long run = 0;
        for (long base = 2; base < k; ++base) {
          run = Predicates.PALINDROME.is(base, k) ? run + 1 : 0;
          if (run == n) {
            return Z.valueOf(k);
          }
        }
      }
    });
  }
}
