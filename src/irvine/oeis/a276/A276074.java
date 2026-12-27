package irvine.oeis.a276;

import irvine.math.z.Z;
import irvine.math.z.ZUtils;
import irvine.oeis.LambdaSequence;

/**
 * A276074 A276076-polynomials evaluated at X=2 over the field GF(2): a(n) = A248663(A276076(n)).
 * @author Gregory Morse
 */
public class A276074 extends LambdaSequence {

  /** Construct the sequence. */
  public A276074() {
    super(0, n -> {
      Z mask = Z.ZERO;
      for (final Z digit : ZUtils.factorialBaseList(Z.valueOf(n))) {
        mask = mask.multiply2().add(digit.isOdd() ? 1 : 0);
      }
      return mask;
    });
  }
}
