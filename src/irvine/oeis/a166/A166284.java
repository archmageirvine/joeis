package irvine.oeis.a166;

import irvine.oeis.base.DyckPathPattern.Mode;
import irvine.oeis.base.DyckPathPatternTriangle;

/**
 * A166284 Number of Dyck paths with no UUU's and no DDD's of semilength n and having k UUDD's (0&lt;=k&lt;=floor(n/2); U=(1,1), D=(1,-1)).
 * @author Gregory Morse
 */
public class A166284 extends DyckPathPatternTriangle {

  /** Construct the sequence. */
  public A166284() {
    super(0, "UUDD", 0, 2, -1, Mode.SHORT_RUNS);
  }
}
