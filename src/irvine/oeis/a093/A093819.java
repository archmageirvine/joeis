package irvine.oeis.a093;

import irvine.math.function.Functions;
import irvine.math.z.Z;
import irvine.oeis.LambdaSequence;

/**
 * A093819 Algebraic degree of sin(2*Pi/n).
 * @author Gregory Morse
 */
public class A093819 extends LambdaSequence {

  /** Construct the sequence. */
  public A093819() {
    super(1, n -> {
      if (n == 4) {
        return Z.ONE;
      }
      final long g = Functions.GCD.l(n, 8);
      return Functions.PHI.z(n).divide(g == 4 ? 4 : g == 8 ? 2 : 1);
    });
  }
}
