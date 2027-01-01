package irvine.oeis.a324;

import irvine.factor.factor.Jaguar;
import irvine.math.function.Functions;
import irvine.math.z.Z;
import irvine.oeis.LambdaSequence;

/**
 * A324371 Product of all primes p dividing n such that the sum of the base p digits of n is less than p, or 1 if no such prime.
 * @author Gregory Morse
 */
public class A324371 extends LambdaSequence {

  /** Construct the sequence. */
  public A324371() {
    super(1, n -> {
      Z product = Z.ONE;
      for (final Z p : Jaguar.factor(n).toZArray()) {
        if (Functions.DIGIT_SUM.l(p.longValue(), n) < p.longValue()) {
          product = product.multiply(p);
        }
      }
      return product;
    });
  }
}
