package irvine.oeis.a231;

import java.util.List;

import irvine.math.function.Functions;
import irvine.math.z.Z;
import irvine.math.z.ZUtils;
import irvine.oeis.LambdaSequence;

/**
 * A231715 For n with a unique factorial base representation n = du*u! + ... + d2*2! + d1*1! (each di in range 0..i, cf. A007623), a(n) = Product_{i=1..u} (gcd(d_i,i+1) mod i+1), where u is given by A084558(n).
 * @author Gregory Morse
 */
public class A231715 extends LambdaSequence {

  /** Construct the sequence. */
  public A231715() {
    super(1, n -> entry(n));
  }

  private static Z entry(final long n) {

    final List<Z> digits = ZUtils.factorialBaseList(Z.valueOf(n));
    Z result = Z.ONE;
    for (int k = 0; k < digits.size(); ++k) {
      final long radix = digits.size() - k + 1L;
      result = result.multiply(Functions.GCD.l(digits.get(k).longValueExact(), radix) % radix);
    }
    return result;
  }
}
