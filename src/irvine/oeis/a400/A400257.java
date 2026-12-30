package irvine.oeis.a400;

import irvine.factor.factor.Jaguar;
import irvine.math.function.Functions;
import irvine.math.z.Z;
import irvine.oeis.LambdaSequence;

/**
 * A400257 If n is in A400256, then a(n) is the number of steps to reach 1 when iterating A003415 (arithmetic derivative), otherwise a(n) = 0.
 * @author Gregory Morse
 */
public class A400257 extends LambdaSequence {

  /** Construct the sequence. */
  public A400257() {
    super(1, n -> {
      Z x = Z.valueOf(n);
      int degree = Jaguar.factor(x).maxExponent();
      int steps = 0;
      while (!x.isOne()) {
        x = Functions.ARD.z(x);
        ++steps;
        if (!x.isOne()) {
          final int next = Jaguar.factor(x).maxExponent();
          if (next != degree - (x.isProbablePrime() ? 0 : 1)) {
            return Z.ZERO;
          }
          degree = next;
        }
      }
      return Z.valueOf(steps);
    });
  }
}
