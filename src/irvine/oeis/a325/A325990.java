package irvine.oeis.a325;

import irvine.factor.factor.Jaguar;
import irvine.factor.util.FactorSequence;
import irvine.math.predicate.Predicates;
import irvine.math.z.Z;
import irvine.oeis.FilterNumberSequence;

/**
 * A325990 Numbers with more than one perfect factorization.
 * @author Gregory Morse
 */
public class A325990 extends FilterNumberSequence {

  /** Construct the sequence. */
  public A325990() {
    super(1, 1, n -> {
      final FactorSequence fs = Jaguar.factor(n);
      for (final Z p : fs.toZArray()) {
        if (!Predicates.PRIME.is(fs.getExponent(p) + 1)) {
          return true;
        }
      }
      return false;
    });
  }
}
