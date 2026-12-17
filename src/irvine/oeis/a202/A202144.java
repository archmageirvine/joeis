package irvine.oeis.a202;

import irvine.math.function.Functions;
import irvine.math.z.Z;
import irvine.oeis.gf.LogarithmicDerivative;

/**
 * A202144 L.g.f.: (-1/3)*log( Sum_{n&gt;=0} (2*n+1)*(-x)^(n*(n+1)/2) ).
 * @author Gregory Morse
 */
public class A202144 extends LogarithmicDerivative {

  /** Construct the sequence. */
  public A202144() {
    super(-3, (n, sum) -> {
      final long k = Functions.SQRT.l(8L * n + 1);
      return k * k == 8L * n + 1 ? Z.valueOf((n & 1) == 0 ? k : -k) : Z.ZERO;
    });
  }
}
