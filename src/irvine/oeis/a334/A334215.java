package irvine.oeis.a334;

import irvine.factor.factor.Jaguar;
import irvine.factor.util.FactorSequence;
import irvine.math.z.Z;
import irvine.oeis.triangle.BoundedLambdaArray;

/**
 * A334215 T(n, k) is the greatest positive integer m such that m^k divides n; square array T(n, k), n, k &gt; 0 read by antidiagonals downwards.
 * @author Gregory Morse
 */
public class A334215 extends BoundedLambdaArray {

  /** Construct the sequence. */
  public A334215() {
    super(1, 1, 1, -1, (n, k) -> {
      final FactorSequence fs = Jaguar.factor(n);
      Z t = Z.ONE;
      for (final Z p : fs.toZArray()) {
        t = t.multiply(p.pow(fs.getExponent(p) / k));
      }
      return t;
    });
  }
}
