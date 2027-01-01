package irvine.oeis.a215;

import irvine.math.predicate.Predicates;
import irvine.math.z.Z;
import irvine.oeis.LambdaSequence;

/**
 * A215467 Length of longest palindromic prefix of (n base 2).
 * @author Gregory Morse
 */
public class A215467 extends LambdaSequence {

  /** Construct the sequence. */
  public A215467() {
    super(0, n -> {
      long k = n;
      while (!Predicates.PALINDROME.is(2, k)) {
        k >>>= 1;
      }
      return Z.valueOf(Math.max(1, Long.SIZE - Long.numberOfLeadingZeros(k)));
    });
  }
}
