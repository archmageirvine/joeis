package irvine.oeis.a113;

import irvine.factor.factor.Jaguar;
import irvine.math.predicate.Predicates;
import irvine.math.z.Z;
import irvine.oeis.FilterSequence;
import irvine.oeis.a005.A005117;

/**
 * A113545 Numbers both pentagon-free and squarefree.
 * @author Gregory Morse
 */
public class A113545 extends FilterSequence {

  /** Construct the sequence. */
  public A113545() {
    super(1, new A005117(), n -> {
      for (final Z d : Jaguar.factor(n).divisors()) {
        if (!d.isOne() && Predicates.POLYGONAL.is(5, d)) {
          return false;
        }
      }
      return true;
    });
  }
}
