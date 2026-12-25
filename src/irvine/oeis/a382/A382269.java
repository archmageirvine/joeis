package irvine.oeis.a382;

import java.util.HashMap;
import java.util.List;
import java.util.Map;

import irvine.math.z.Z;
import irvine.math.z.ZUtils;
import irvine.oeis.LambdaSequence;
import irvine.oeis.transform.FactorialDigitArithmetic;

/**
 * A382269 The factorial base expansion of a(n) is, when read from right to left, the ordinal transform of that of n.
 * @author Gregory Morse
 */
public class A382269 extends LambdaSequence {

  /** Construct the sequence. */
  public A382269() {
    super(0, n -> relabel(n));
  }

  private static Z relabel(final long n) {
    if (n == 0) {
      return Z.ZERO;
    }
    final List<Z> d = ZUtils.factorialBaseList(Z.valueOf(n));
    final Map<Z, Integer> labels = new HashMap<>();
    for (int k = d.size() - 1; k >= 0; --k) {
      d.set(k, Z.valueOf(labels.merge(d.get(k), 1, Integer::sum)));
    }
    return FactorialDigitArithmetic.value(d);
  }
}
