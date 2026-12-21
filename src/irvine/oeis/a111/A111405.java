package irvine.oeis.a111;

import irvine.math.function.Functions;
import irvine.math.z.Z;
import irvine.oeis.LambdaSequence;

/**
 * A111405 a(n) = f(f(n+1)) - f(f(n)), where f(0) = 0 and f(m) = bigomega(m) = A001222(m) for m &gt; 0.
 * @author Gregory Morse
 */
public class A111405 extends LambdaSequence {

  /** Construct the sequence. */
  public A111405() {
    super(0, n ->
      ((Z.valueOf(n).add(1).equals(Z.ZERO) ? Z.ZERO : Functions.BIG_OMEGA.z(Z.valueOf(n)
        .add(1))).equals(Z.ZERO) ? Z.ZERO : Functions.BIG_OMEGA.z(Z.valueOf(n)
        .add(1).equals(Z.ZERO) ? Z.ZERO : Functions.BIG_OMEGA.z(Z.valueOf(n).add(1))))
        .subtract((Z.valueOf(n).equals(Z.ZERO) ? Z.ZERO : Functions.BIG_OMEGA.z(n)).equals(Z.ZERO) ? Z.ZERO : Functions.BIG_OMEGA.z(Z.valueOf(n).equals(Z.ZERO) ? Z.ZERO : Functions.BIG_OMEGA.z(n))));
  }
}
