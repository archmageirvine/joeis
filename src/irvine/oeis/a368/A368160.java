package irvine.oeis.a368;

import java.util.List;

import irvine.math.z.Z;
import irvine.math.z.ZUtils;
import irvine.oeis.LambdaSequence;

/**
 * A368160 For any n &gt; 0, a(n) is obtained by interpreting the factorial base expansion of n in base m + 1, where m is the maximum digit in the factorial base expansion of n; a(0) = 0.
 * @author Gregory Morse
 */
public class A368160 extends LambdaSequence {

  /** Construct the sequence. */
  public A368160() {
    super(0, n -> entry(n));
  }

  private static Z entry(final long n) {

    final List<Z> d = ZUtils.factorialBaseList(Z.valueOf(n));
    final long base = d.stream().mapToLong(Z::longValueExact).max().orElse(0) + 1;
    Z result = Z.ZERO;
    for (final Z x : d) {
      result = result.multiply(base).add(x);
    }
    return result;
  }
}
