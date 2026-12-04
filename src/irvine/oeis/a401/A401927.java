package irvine.oeis.a401;

import java.util.List;

import irvine.math.function.Functions;
import irvine.math.function.PrimorialBase;
import irvine.math.z.Z;
import irvine.oeis.LambdaSequence;

/**
 * A401927 a(n) = A108951(A328571(n)), where A108951 is fully multiplicative with a(p) = p# (A034386), and A328571(n) = A007947(A276086(n)), i.e., the squarefree kernel of the primorial base exp-function.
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
