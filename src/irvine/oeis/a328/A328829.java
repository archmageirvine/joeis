package irvine.oeis.a328;

import java.util.List;

import irvine.math.function.Functions;
import irvine.math.function.PrimorialBase;
import irvine.math.z.Z;
import irvine.oeis.LambdaSequence;

/**
 * A328829 Index of the least significant digit &gt; 1 in the primorial base expansion of A276086(n), 0 if no such digit exists.
 * @author Gregory Morse
 */
public class A328829 extends LambdaSequence {

  /** Construct the sequence. */
  public A328829() {
    super(0, A328829::compute);
  }

  private static Z compute(final long n) {
    final List<Z> digits = PrimorialBase.primorialBaseList(Functions.PRIMORIAL_BASE_EXP.z(n));
    for (int k = digits.size() - 1; k >= 0; --k) {
      if (digits.get(k).compareTo(Z.ONE) > 0) {
        return Z.valueOf(digits.size() - k);
      }
    }
    return Z.ZERO;
  }
}
