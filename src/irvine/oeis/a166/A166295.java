package irvine.oeis.a166;

import irvine.oeis.base.DyckPathPattern.Mode;
import irvine.oeis.base.DyckPathPatternTriangle;

/**
 * A166295 Triangle read by rows: T(n,k) is the number of Dyck paths with no UUU's and no DDD's, of semilength n and having k UUDUDD's starting at level 0 (0 &lt;= k &lt;= floor(n/3); U=(1,1), D=(1,-1)).
 * @author Gregory Morse
 */
public class A166295 extends DyckPathPatternTriangle {

  /** Construct the sequence. */
  public A166295() {
    super(0, "UUDUDD", 0, 3, 0, Mode.SHORT_RUNS);
  }
}
