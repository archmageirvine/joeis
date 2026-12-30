package irvine.oeis.a249;

import irvine.math.predicate.Predicates;
import irvine.math.z.Binomial;
import irvine.math.z.Z;
import irvine.oeis.LambdaSequence;

/**
 * A249442 a(n) is the smallest m such that binomial(n,m) is not squarefree, or a(n)=0, if there is no such m.
 * @author Gregory Morse
 */
public class A249442 extends LambdaSequence {

  /** Construct the sequence. */
  public A249442() {
    super(0, n -> {
      for (int k = 1; k <= n / 2; ++k) {
        if (!Predicates.SQUARE_FREE.is(Binomial.binomial(n, k))) {
          return Z.valueOf(k);
        }
      }
      return Z.ZERO;
    });
  }
}
