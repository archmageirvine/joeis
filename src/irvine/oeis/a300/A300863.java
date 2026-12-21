package irvine.oeis.a300;

import irvine.math.z.Z;
import irvine.oeis.tree.EnrichedPTrees;

/**
 * A300863 Signed recurrence over enriched p-trees: a(n) = (-1)^(n - 1) + Sum_{y1 + ... + yk = n, y1 &gt;= ... &gt;= yk &gt; 0, k &gt; 1} a(y1) * ... * a(yk).
 * @author Gregory Morse
 */
public class A300863 extends EnrichedPTrees {

  /** Construct the sequence. */
  public A300863() {
    super(1, k -> (k & 1) == 0 ? Z.NEG_ONE : Z.ONE, false, false);
  }
}
