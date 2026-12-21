package irvine.oeis.a166;

import irvine.oeis.base.DyckPathRunTriangle;

/**
 * A166285 Triangle read by rows: T(n,k) is the number of Dyck paths with no UUU's and no DDD's, of semilength n having k peak plateaux (0 &lt;= k &lt;= floor(n/3); U=(1,1), D=(1,-1)).
 * @author Gregory Morse
 */
public class A166285 extends DyckPathRunTriangle {

  /** Construct the sequence. */
  public A166285() {
    super(Mode.SHORT_RUNS, Statistic.DOUBLE_PLATEAUX, n -> n / 3);
  }
}
