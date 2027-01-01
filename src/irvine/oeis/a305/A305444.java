package irvine.oeis.a305;

import irvine.factor.factor.Jaguar;
import irvine.math.z.Z;
import irvine.oeis.LambdaSequence;

/**
 * A305444 a(n) = Product_{p is odd and prime and divisor of n} (p - 2).
 * @author Gregory Morse
 */
public class A305444 extends LambdaSequence {

  /** Construct the sequence. */
  public A305444() {
    super(1, n -> {
      Z prod = Z.ONE;
      for (final Z p : Jaguar.factor(n).toZArray()) {
        if (p.isOdd()) {
          prod = prod.multiply(p.subtract(2));
        }
      }
      return prod;
    });
  }
}
