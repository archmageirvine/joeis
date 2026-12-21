package irvine.oeis.a322;

import irvine.math.q.Q;
import irvine.math.z.Z;
import irvine.oeis.LambdaSequence;

/**
 * A322908 The determinant of an n X n Toeplitz matrix M(n) whose first row consists of successive positive integer numbers 1, ..., n and whose first column consists of 1, n + 1, ..., 2*n - 1.
 * @author Gregory Morse
 */
public class A322908 extends LambdaSequence {

  /** Construct the sequence. */
  public A322908() {
    super(1, n -> {
      final Q value = new Q(Z.valueOf(-1).pow(Z.valueOf(n).subtract(1)).multiply(Z.valueOf(3).multiply(n).add(1)
        .multiply(Z.valueOf(n).add(1).pow(Z.valueOf(n).subtract(1))).subtract(Z.valueOf(n).subtract(1)
        .pow(n))), 4);
      if (!value.isInteger()) {
        throw new ArithmeticException("Nonintegral coefficient");
      }
      return value.num();
    });
  }
}
