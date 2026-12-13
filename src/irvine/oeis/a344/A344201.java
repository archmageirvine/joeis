package irvine.oeis.a344;

import irvine.factor.factor.Jaguar;
import irvine.factor.util.FactorSequence;
import irvine.math.z.Z;
import irvine.oeis.a000.A000027;
import irvine.oeis.transform.SimpleTransformSequence;

/**
 * A344201 Number of cyclic subgroups of the group (C_n)^n, where C_n is the cyclic group of order n.
 * @author Gregory Morse
 */
public class A344201 extends SimpleTransformSequence {

  /** Construct the sequence. */
  public A344201() {
    super(new A000027(), n -> {
      final FactorSequence fs = Jaguar.factor(n);
      Z result = Z.ONE;
      for (final Z p : fs.toZArray()) {
        final Z step = p.pow(n.subtract(1));
        final Z base = p.pow(n).subtract(1).divide(p.subtract(1));
        Z primary = Z.ONE;
        Z term = base;
        for (int k = 0; k < fs.getExponent(p); ++k) {
          primary = primary.add(term);
          term = term.multiply(step);
        }
        result = result.multiply(primary);
      }
      return result;
    });
  }
}
