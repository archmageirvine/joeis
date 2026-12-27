package irvine.oeis.a254;

import irvine.math.predicate.Predicates;
import irvine.math.z.Z;
import irvine.oeis.LambdaSequence;

/**
 * A254572 Least multiple of n that is abundant or perfect (A023196).
 * @author Gregory Morse
 */
public class A254572 extends LambdaSequence {

  /** Construct the sequence. */
  public A254572() {
    super(1, n -> {
      Z m = Z.valueOf(n);
      while (Predicates.DEFICIENT.is(m)) {
        m = m.add(n);
      }
      return m;
    });
  }
}
