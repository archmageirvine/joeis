package irvine.oeis.a348;

import java.util.List;

import irvine.math.function.Functions;
import irvine.math.z.Z;
import irvine.math.z.ZUtils;
import irvine.oeis.LambdaSequence;

/**
 * A348138 For any number n with factorial base representation (d_1, ..., d_k), for i = 1..k, let f_i be the number of i's in (d_1, ..., d_k); the factorial base representation of a(n) is (f_1, ..., f_k).
 * @author Gregory Morse
 */
public class A348138 extends LambdaSequence {

  /** Construct the sequence. */
  public A348138() {
    super(0, n -> entry(n));
  }

  private static Z entry(final long n) {

    final List<Z> d = ZUtils.factorialBaseList(Z.valueOf(n));
    final int[] freq = new int[d.size() + 1];
    for (final Z x : d) {
      ++freq[x.intValueExact()];
    }
    Z sum = Z.ZERO;
    for (int k = 1; k < freq.length; ++k) {
      sum = sum.add(Functions.FACTORIAL.z(freq.length - k).multiply(freq[k]));
    }
    return sum;
  }
}
