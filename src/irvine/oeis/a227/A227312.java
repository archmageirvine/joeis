package irvine.oeis.a227;

import irvine.math.function.Functions;
import irvine.math.z.Z;
import irvine.oeis.gf.LogarithmicDerivative;

/**
 * A227312 L.g.f.: log(1 + 2*Sum_{n&gt;=1} 2^n * x^(n^2)).
 * @author Gregory Morse
 */
public class A227312 extends LogarithmicDerivative {

  /** Construct the sequence. */
  public A227312() {
    super(1, (n, sum) -> {
      final int k = Functions.SQRT.i(n);
      return k * k == n ? Z.ONE.shiftLeft(k + 1) : Z.ZERO;
    });
  }
}
