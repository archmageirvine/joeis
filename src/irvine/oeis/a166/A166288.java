package irvine.oeis.a166;

import irvine.oeis.base.DyckPathPattern.Mode;
import irvine.oeis.base.DyckPathPatternTriangle;

/**
 * A166288 Triangle read by rows: T(n,k) is the number of Dyck paths with no UUU's and no DDD's, of semilength n and having k UDUD's (0&lt;=k &lt;= n-1; U=(1,1), D=(1,-1)).
 * @author Gregory Morse
 */
public class A166288 extends DyckPathPatternTriangle {

  /** Construct the sequence. */
  public A166288() {
    super(1, "UDUD", 1, 1, -1, Mode.SHORT_RUNS);
  }
}
