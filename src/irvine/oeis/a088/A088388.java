package irvine.oeis.a088;

import irvine.factor.factor.Jaguar;
import irvine.factor.util.FactorSequence;
import irvine.math.z.Z;
import irvine.oeis.LambdaSequence;

/**
 * A088388 Exponent of the largest prime power factor of n, a(1)=0.
 * @author Gregory Morse
 */
public class A088388 extends LambdaSequence {

  /** Construct the sequence. */
  public A088388() {
    super(1, n -> {
      final FactorSequence fs = Jaguar.factor(n);
      Z max = Z.ZERO;
      int e = 0;
      for (final Z p : fs.toZArray()) {
        final Z q = p.pow(fs.getExponent(p));
        if (q.compareTo(max) > 0) {
          max = q;
          e = fs.getExponent(p);
        }
      }
      return Z.valueOf(e);
    });
  }
}
