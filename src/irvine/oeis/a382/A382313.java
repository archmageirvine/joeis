package irvine.oeis.a382;

import java.util.HashMap;
import java.util.List;
import java.util.Map;

import irvine.math.z.Z;
import irvine.math.z.ZUtils;
import irvine.oeis.LambdaSequence;
import irvine.oeis.transform.FactorialDigitArithmetic;

/**
 * A382313 The factorial base expansion of a(n) corresponds to the restricted growth sequence of that of n (when read from right to left).
 * @author Gregory Morse
 */
public class A382313 extends LambdaSequence {

  /** Construct the sequence. */
  public A382313() {
    super(0, n -> relabel(n));
  }

  private static Z relabel(final long n) {
    if (n == 0) {
      return Z.ZERO;
    }
    final List<Z> d = ZUtils.factorialBaseList(Z.valueOf(n));
    final Map<Z, Integer> labels = new HashMap<>();
    for (int k = d.size() - 1; k >= 0; --k) {
      d.set(k, Z.valueOf(labels.computeIfAbsent(d.get(k), key -> labels.size() + 1)));
    }
    return FactorialDigitArithmetic.value(d);
  }
}
