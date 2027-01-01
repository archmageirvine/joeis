package irvine.oeis.a162;

import irvine.factor.factor.Jaguar;
import irvine.math.z.Z;
import irvine.oeis.LambdaSequence;

/**
 * A162325 a(n) = the largest divisor of n such that this and every smaller divisor of n are all coprime to each other.
 * @author Gregory Morse
 */
public class A162325 extends LambdaSequence {

  /** Construct the sequence. */
  public A162325() {
    super(1, n -> {
      final Z[] d = Jaguar.factor(n).divisorsSorted();
      Z product = Z.ONE;
      Z last = Z.ONE;
      for (final Z v : d) {
        if (!product.gcd(v).isOne()) {
          break;
        }
        product = product.multiply(v);
        last = v;
      }
      return last;
    });
  }
}
