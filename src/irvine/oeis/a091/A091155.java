package irvine.oeis.a091;

import irvine.math.predicate.Predicates;
import irvine.math.z.Z;
import irvine.oeis.FilterSequence;
import irvine.oeis.a000.A000027;

/**
 * A091155 Numbers m such that m - 2^k is squarefree for all 1 &lt;= 2^k &lt; m.
 * @author Gregory Morse
 */
public class A091155 extends FilterSequence {

  /** Construct the sequence. */
  public A091155() {
    super(1, new A000027(), n -> {
      for (Z k = Z.ONE; k.compareTo(n) < 0; k = k.multiply2()) {
        if (!Predicates.SQUARE_FREE.is(n.subtract(k))) {
          return false;
        }
      }
      return !n.isOne();
    });
  }
}
