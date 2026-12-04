package irvine.oeis.a289;

import java.util.List;

import irvine.math.function.Functions;
import irvine.math.function.PrimorialBase;
import irvine.math.z.Z;
import irvine.oeis.LambdaSequence;

/**
 * A289234 In primorial base: a(n) is obtained by replacing each nonzero digit of n with its inverse (see Comments for precise definition).
 * @author Gregory Morse
 */
public class A289234 extends LambdaSequence {

  /** Construct the sequence. */
  public A289234() {
    super(0, A289234::compute);
  }

  private static Z compute(final long n) {
    final List<Z> digits = PrimorialBase.primorialBaseList(Z.valueOf(n));
    Z result = Z.ZERO;
    for (int k = 0; k < digits.size(); ++k) {
      final Z d = digits.get(k);
      final int j = digits.size() - 1 - k;
      if (!d.isZero()) {
        result = result.add(d.modInverse(Functions.PRIME.z(j + 1)).multiply(Functions.PRIMORIAL_COUNT.z(j)));
      }
    }
    return result;
  }
}
