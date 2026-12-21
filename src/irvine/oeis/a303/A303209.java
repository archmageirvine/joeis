package irvine.oeis.a303;

import irvine.math.q.Q;
import irvine.math.z.Z;
import irvine.oeis.LambdaSequence;

/**
 * A303209 Number of total dominating sets in the n X n rook complement graph.
 * @author Gregory Morse
 */
public class A303209 extends LambdaSequence {

  /** Construct the sequence. */
  public A303209() {
    super(1, n -> {
      final Q value = new Q(Z.valueOf(2).pow(Z.valueOf(n).pow(2)).subtract(Z.valueOf(2).multiply(n)
        .multiply(Z.ONE.shiftLeft(n).subtract(1))).subtract(Z.valueOf(n).pow(2).multiply(2)
        .multiply(Z.valueOf(2).pow(Z.valueOf(n).subtract(1)).subtract(1).pow(2)))).add(new Q(Z.valueOf(n)
        .pow(2).multiply(Z.valueOf(n).subtract(1).pow(2)), 2)).add(Z.valueOf(n).pow(2)).subtract(1);
      if (!value.isInteger()) {
        throw new ArithmeticException("Nonintegral coefficient");
      }
      return value.num();
    });
  }
}
