package irvine.oeis.a330;

import irvine.math.predicate.Predicates;
import irvine.math.z.Z;
import irvine.oeis.LambdaSequence;

/**
 * A330717 a(n) is the greatest binary palindrome of the form floor(n/2^k) with k &gt;= 0.
 * @author Gregory Morse
 */
public class A330717 extends LambdaSequence {

  /** Construct the sequence. */
  public A330717() {
    super(0, n -> {
      long v = n;
      while (!Predicates.PALINDROME.is(2, v)) {
        v >>>= 1;
      }
      return Z.valueOf(v);
    });
  }
}
