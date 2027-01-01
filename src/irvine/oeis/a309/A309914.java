package irvine.oeis.a309;

import irvine.math.function.Functions;
import irvine.math.z.Z;
import irvine.oeis.LambdaSequence;

/**
 * A309914 Distance from n to closest triangular number that is different from n.
 * @author Gregory Morse
 */
public class A309914 extends LambdaSequence {

  /** Construct the sequence. */
  public A309914() {
    super(0, n -> {
      final Z t = Z.valueOf(n).multiply(8).add(1).sqrt().subtract(1).divide2();
      final Z lower = Z.valueOf(n).subtract(Functions.TRIANGULAR.z(t));
      return lower.isZero() ? t.max(Z.ONE) : lower.min(t.add(1).subtract(lower));
    });
  }
}
