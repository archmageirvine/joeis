package irvine.oeis.a113;

import irvine.factor.factor.Jaguar;
import irvine.math.predicate.Predicates;
import irvine.math.z.Z;
import irvine.oeis.FilterSequence;

/**
 * A113544 Numbers simultaneously pentagon-free, squarefree and triangle-free.
 * @author Gregory Morse
 */
public class A113544 extends FilterSequence {

  /** Construct the sequence. */
  public A113544() {
    super(1, new A113543(), n -> {
      for (final Z d : Jaguar.factor(n).divisors()) {
        if (!d.isOne() && Predicates.POLYGONAL.is(5, d)) {
          return false;
        }
      }
      return true;
    });
  }
}
