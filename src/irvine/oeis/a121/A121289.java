package irvine.oeis.a121;

import irvine.math.function.Functions;
import irvine.math.z.Z;
import irvine.oeis.LambdaSequence;

/**
 * A121289 a(n) = n/(largest triangular number dividing n).
 * @author Gregory Morse
 */
public class A121289 extends LambdaSequence {

  /** Construct the sequence. */
  public A121289() {
    super(0, n -> {
      if (n == 0) {
        return Z.ZERO;
      }
      final Z t = Z.valueOf(n);
      Z k = t.multiply(8).add(1).sqrt().subtract(1).divide2();
      while (!t.mod(Functions.TRIANGULAR.z(k)).isZero()) {
        k = k.subtract(1);
      }
      return t.divide(Functions.TRIANGULAR.z(k));
    });
  }
}
