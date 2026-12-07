package irvine.oeis.a351;

import java.util.List;

import irvine.math.function.PrimorialBase;
import irvine.math.z.Z;
import irvine.oeis.LambdaSequence;

/**
 * A351567 The second least significant nonzero digit in the primorial base expansion of n, or 0 if there is no such digit.
 * @author Gregory Morse
 */
public class A351567 extends LambdaSequence {

  /** Construct the sequence. */
  public A351567() {
    super(0, A351567::compute);
  }

  private static Z compute(final long n) {
    final List<Z> digits = PrimorialBase.primorialBaseList(Z.valueOf(n));
    int count = 0;
    for (int k = digits.size() - 1; k >= 0; --k) {
      final Z digit = digits.get(k);
      if (!digit.isZero() && ++count == 2) {
        return digit;
      }
    }
    return Z.ZERO;
  }
}
