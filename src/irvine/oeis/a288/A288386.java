package irvine.oeis.a288;

import java.util.HashMap;
import java.util.Map;

import irvine.math.z.Z;
import irvine.oeis.base.DyckPathPeakLevels;
import irvine.oeis.triangle.LambdaTable;

/**
 * A288386 Number T(n,k) of Dyck paths of semilength n such that no positive level has fewer than k peaks; triangle T(n,k), n &gt;= 0, 0 &lt;= k &lt;= n, read by rows.
 * @author Gregory Morse
 */
public class A288386 extends LambdaTable {

  private A288386(final Map<Integer, DyckPathPeakLevels> counters) {
    super(0, 0, n -> new Integer[] {0, n},
      (n, k) -> k >= n - k ? Z.ONE : counters.computeIfAbsent(k, m -> new DyckPathPeakLevels(m, j -> true)).count(n));
  }

  /** Construct the sequence. */
  public A288386() {
    this(new HashMap<>());
  }
}
