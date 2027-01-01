package irvine.oeis.a113;

import irvine.factor.factor.Jaguar;
import irvine.math.predicate.Predicates;
import irvine.math.z.Z;
import irvine.oeis.FilterSequence;

/**
 * A113626 Numbers simultaneously heptagon-free, pentagon-free, squarefree and triangle-free.
 * @author Gregory Morse
 */
public class A113626 extends FilterSequence {

  /** Construct the sequence. */
  public A113626() {
    super(1, new A113544(), n -> {
      for (final Z d : Jaguar.factor(n).divisors()) {
        if (!d.isOne() && Predicates.POLYGONAL.is(7, d)) {
          return false;
        }
      }
      return true;
    });
  }
}
