package irvine.oeis.a400;

import java.util.HashMap;
import java.util.Map;

import irvine.math.z.Z;
import irvine.oeis.PermutationCycleCounter;
import irvine.oeis.triangle.LambdaTriangle;

/**
 * A400421 Triangle T(n,k) read by rows: number of permutations of [n] in which every occurring cycle length has multiplicity k, n &gt;= 0, 0 &lt;= k &lt;= n.
 * @author Gregory Morse
 */
public class A400421 extends LambdaTriangle {

  /** Construct the sequence. */
  public A400421() {
    this(new HashMap<>());
  }

  private A400421(final Map<Integer, PermutationCycleCounter> counters) {
    super(0, (n, k) -> k == 0 ? (n == 0 ? Z.ONE : Z.ZERO)
      : (n % k != 0 ? Z.ZERO : counters.computeIfAbsent(k, PermutationCycleCounter::uniform).count(n)));
  }
}
