package irvine.oeis.a166;

import irvine.oeis.base.DyckPathPattern.Mode;
import irvine.oeis.base.DyckPathPatternTriangle;

/**
 * A166291 Triangle read by rows: T(n,k) is the number of Dyck paths with no UUU's and no DDD's, of semilength n and having k peaks at odd level (0&lt;=k&lt;=n; U=(1,1), D=(1,-1)).
 * @author Gregory Morse
 */
public class A166291 extends DyckPathPatternTriangle {

  /** Construct the sequence. */
  public A166291() {
    super(0, "UD", 0, 0, 1, h -> (h & 1) == 0, Mode.SHORT_RUNS);
  }
}
