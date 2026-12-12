package irvine.oeis.a162;

import irvine.oeis.base.DyckPathPattern.Mode;
import irvine.oeis.base.DyckPathPatternTriangle;

/**
 * A162986 Number of Dyck paths with no UUU's and no DDD's of semilength n and having k UD's starting at level 0 (i.e., hills); (0 &lt;= k &lt;= n; U=(1,1), D=(1,-1)).
 * @author Gregory Morse
 */
public class A162986 extends DyckPathPatternTriangle {

  /** Construct the sequence. */
  public A162986() {
    super(0, "UD", 0, 1, 0, Mode.SHORT_RUNS);
  }
}
