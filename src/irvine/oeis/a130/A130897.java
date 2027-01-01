package irvine.oeis.a130;

import irvine.factor.factor.Jaguar;
import irvine.factor.util.FactorSequence;
import irvine.math.predicate.Predicates;
import irvine.math.z.Z;
import irvine.oeis.FilterSequence;
import irvine.oeis.a000.A000027;

/**
 * A130897 Numbers that are not exponentially squarefree.
 * @author Gregory Morse
 */
public class A130897 extends FilterSequence {

  /** Construct the sequence. */
  public A130897() {
    super(1, new A000027(), n -> {
      final FactorSequence fs = Jaguar.factor(n);
      for (final Z p : fs.toZArray()) {
        if (!Predicates.SQUARE_FREE.is(fs.getExponent(p))) {
          return true;
        }
      }
      return false;
    });
  }
}
