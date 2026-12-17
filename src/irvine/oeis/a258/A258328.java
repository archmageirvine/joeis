package irvine.oeis.a258;

import irvine.math.function.Functions;
import irvine.math.z.Z;
import irvine.oeis.gf.LogarithmicDerivative;

/**
 * A258328 L.g.f.: log(1 + Sum_{n&gt;=1} x^(n^2) + x^(3*n^2) ).
 * @author Gregory Morse
 */
public class A258328 extends LogarithmicDerivative {

  /** Construct the sequence. */
  public A258328() {
    super(1, (n, sum) -> {
      final int j = Functions.SQRT.i(n);
      final int k = Functions.SQRT.i(n / 3);
      return j * j == n || 3 * k * k == n ? Z.ONE : Z.ZERO;
    });
  }
}
