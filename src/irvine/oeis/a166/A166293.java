package irvine.oeis.a166;

import irvine.oeis.base.DyckPathPattern.Mode;
import irvine.oeis.base.DyckPathPatternTriangle;

/**
 * A166293 Triangle read by rows: T(n,k) is the number of Dyck paths with no UUU's and no DDD's, of semilength n and having k peaks at even level (0&lt;=k&lt;=n-1; U=(1,1), D=(1,-1)).
 * @author Gregory Morse
 */
public class A166293 extends DyckPathPatternTriangle {

  /** Construct the sequence. */
  public A166293() {
    super(1, "UD", 0, 1, 1, h -> (h & 1) == 1, Mode.SHORT_RUNS);
  }
}
