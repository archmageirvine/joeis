package irvine.oeis.a231;

import java.util.List;

import irvine.math.z.Z;
import irvine.math.z.ZUtils;
import irvine.oeis.LambdaSequence;
import irvine.oeis.transform.FactorialDigitArithmetic;

/**
 * A231720 a(0)=1, after which, for any n uniquely written as du*u! + ... + d2*2! + d1*1! (each di in range 0..i), a(n) = (du+1)*(u+1)! + ... + (d2+1)*3! + (d1+1)*2! + 1; the natural numbers with their factorial base representation (A007623) shifted left one step and each digit incremented by one, converted back to decimal.
 * @author Gregory Morse
 */
public class A231720 extends LambdaSequence {

  /** Construct the sequence. */
  public A231720() {
    super(0, n -> entry(n));
  }

  private static Z entry(final long n) {

    if (n == 0) {
      return Z.ONE;
    }
    final List<Z> digits = ZUtils.factorialBaseList(Z.valueOf(n));
    digits.replaceAll(d -> d.add(1));
    digits.add(Z.ONE);
    return FactorialDigitArithmetic.value(digits);
  }
}
