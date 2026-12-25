package irvine.oeis.a276;

import java.util.List;

import irvine.math.z.Z;
import irvine.math.z.ZUtils;
import irvine.oeis.LambdaSequence;
import irvine.oeis.transform.FactorialDigitArithmetic;

/**
 * A276008 Substitute ones for all nonzero digits in factorial base representation of n: a(n) = A059590(A275727(n)).
 * @author Gregory Morse
 */
public class A276008 extends LambdaSequence {

  /** Construct the sequence. */
  public A276008() {
    super(0, n -> entry(n));
  }

  private static Z entry(final long n) {

    final List<Z> d = ZUtils.factorialBaseList(Z.valueOf(n));
    d.replaceAll(x -> x.isZero() ? Z.ZERO : Z.ONE);
    return FactorialDigitArithmetic.value(d);
  }
}
