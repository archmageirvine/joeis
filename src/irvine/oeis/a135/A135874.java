package irvine.oeis.a135;

import irvine.factor.factor.Jaguar;
import irvine.math.z.Z;
import irvine.oeis.LambdaSequence;

/**
 * A135874 Multiply the positive divisors of n in order (starting at 1). a(n) is the smallest such partial product that is &gt;= n.
 * @author Gregory Morse
 */
public class A135874 extends LambdaSequence {

  /** Construct the sequence. */
  public A135874() {
    super(1, n -> {
      final Z[] d = Jaguar.factor(n).divisorsSorted();
      Z product = Z.ONE;
      for (final Z v : d) {
        product = product.multiply(v);
        if (product.compareTo(Z.valueOf(n)) >= 0) {
          break;
        }
      }
      return product;
    });
  }
}
