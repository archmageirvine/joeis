package irvine.oeis.a208;

import irvine.factor.factor.Jaguar;
import irvine.factor.util.FactorSequence;
import irvine.math.z.Z;
import irvine.oeis.a000.A000027;
import irvine.oeis.transform.SimpleTransformSequence;

/**
 * A208133 Total number of subgroups of rank &lt;= 2 of a certain class of abelian groups of order n defined as direct products of Z/(mZ) X Z/(kZ) with m|k.
 * @author Gregory Morse
 */
public class A208133 extends SimpleTransformSequence {

  /** Construct the sequence. */
  public A208133() {
    super(new A000027(), n -> {
      final FactorSequence fs = Jaguar.factor(n);
      Z result = Z.ONE;
      for (final Z p : fs.toZArray()) {
        final int e = fs.getExponent(p);
        Z factor = Z.ZERO;
        Z power = Z.ONE;
        for (int k = 0; k <= e / 2; ++k) {
          factor = factor.add(power.multiply((long) (e / 2 - k + 1) * (e - 2 * k + 1)));
          power = power.multiply(p);
        }
        result = result.multiply(factor);
      }
      return result;
    });
  }
}
