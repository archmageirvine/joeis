package irvine.oeis.a229;

import irvine.factor.factor.Jaguar;
import irvine.math.z.Z;
import irvine.oeis.LambdaSequence;

/**
 * A229336 Product of sums of elements of nonempty subsets of divisors of n.
 * @author Gregory Morse
 */
public class A229336 extends LambdaSequence {

  /** Construct the sequence. */
  public A229336() {
    super(1, n -> {
      final Z[] d = Jaguar.factor(n).divisors();
      final Z limit = Z.ONE.shiftLeft(d.length);
      Z product = Z.ONE;
      for (Z mask = Z.ONE; mask.compareTo(limit) < 0; mask = mask.add(1)) {
        Z sum = Z.ZERO;
        for (int k = 0; k < d.length; ++k) {
          if (mask.testBit(k)) {
            sum = sum.add(d[k]);
          }
        }
        product = product.multiply(sum);
      }
      return product;
    });
  }
}
