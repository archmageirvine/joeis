package irvine.oeis.a402;

import java.util.HashSet;
import java.util.LinkedHashMap;
import java.util.Map;
import java.util.Set;

import irvine.math.function.Functions;
import irvine.math.z.Z;
import irvine.oeis.Sequence0;

/**
 * A402571 Number of distinct words A400826(m), A400826(C(m)), ..., A400826(C^(n-1)(m)) over the numbers m that reach 1 in exactly n steps of the Collatz map C (m -&gt; m/2 if m even, m -&gt; 3m+1 if m odd).
 * @author Sean A. Irvine
 */
public class A402571 extends Sequence0 {

  private Map<Z, String> mLevel = new LinkedHashMap<>();
  {
    mLevel.put(Z.ONE, "");
  }

  private int g(final Z n) {
    if (Z.ONE.equals(n)) {
      return 0;
    }
    final int v = Functions.VALUATION.i(n, 2);
    // n is a power of 2.
    Z t = n;
    while (t.isEven()) {
      t = t.divide(Z.TWO);
    }
    if (Z.ONE.equals(t)) {
      return v & 1;
    }
    if (n.isEven()) {
      return 1 - (v & 1);
    }
    return (Functions.VALUATION.i(n.add(Z.ONE), 2) & 1) != 0 ? 2 : 1;
  }

  private void advance() {
    final Map<Z, String> next = new LinkedHashMap<>();
    for (final Map.Entry<Z, String> entry : mLevel.entrySet()) {
      final Z z = entry.getKey();
      final String w = entry.getValue();
      final Z y1 = z.multiply(Z.TWO);
      next.put(y1, (char) ('0' + g(y1)) + w);
      if (z.compareTo(Z.valueOf(4)) > 0 && z.mod(Z.SIX).equals(Z.FOUR)) {
        final Z y2 = z.subtract(Z.ONE).divide(Z.THREE);
        next.put(y2, (char) ('0' + g(y2)) + w);
      }
    }
    mLevel = next;
  }

  @Override
  public Z next() {
    if (mLevel == null) {
      return null;
    }
    // Count distinct tuples (represented by strings).
    final Set<String> distinct = new HashSet<>(mLevel.values());
    final Z result = Z.valueOf(distinct.size());
    advance();
    return result;
  }
}
