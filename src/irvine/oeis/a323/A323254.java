package irvine.oeis.a323;

import irvine.math.q.Q;
import irvine.math.z.Z;
import irvine.oeis.LambdaSequence;

/**
 * A323254 The determinant of an n X n Toeplitz matrix M(n) whose first row consists of successive positive integer numbers 2*n - 1, n - 1, ..., 1 and whose first column consists of 2*n - 1, 2*n - 2, ..., n.
 * @author Gregory Morse
 */
public class A323254 extends LambdaSequence {

  /** Construct the sequence. */
  public A323254() {
    super(1, n -> {
      final Q value = new Q(Z.valueOf(n).add(1).pow(Z.valueOf(n).subtract(1)).multiply(n)).add(new Q(Z.valueOf(n)
        .subtract(1), 4).multiply(Z.valueOf(n).subtract(1).pow(Z.valueOf(n).subtract(1)).add(Z.valueOf(n)
        .add(1).pow(Z.valueOf(n).subtract(1)))));
      if (!value.isInteger()) {
        throw new ArithmeticException("Nonintegral coefficient");
      }
      return value.num();
    });
  }
}
