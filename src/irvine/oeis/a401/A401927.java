package irvine.oeis.a401;

import java.util.List;

import irvine.math.function.Functions;
import irvine.math.function.PrimorialBase;
import irvine.math.z.Z;
import irvine.oeis.LambdaSequence;

/**
 * A401927 Primorial inflation of the squarefree kernel of A276086(n).
 * @author Gregory Morse
 */
public class A401927 extends LambdaSequence {

  /** Construct the sequence. */
  public A401927() {
    super(0, A401927::compute);
  }

  private static Z compute(final long n) {
    final List<Z> digits = PrimorialBase.primorialBaseList(Z.valueOf(n));
    Z result = Z.ONE;
    for (int k = 0; k < digits.size(); ++k) {
      if (!digits.get(k).isZero()) {
        result = result.multiply(Functions.PRIMORIAL_COUNT.z(digits.size() - k));
      }
    }
    return result;
  }
}
