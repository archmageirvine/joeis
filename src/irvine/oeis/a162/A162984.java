package irvine.oeis.a162;

import irvine.oeis.base.DyckPathPattern.Mode;
import irvine.oeis.base.DyckPathPatternTriangle;

/**
 * A162984 Number of Dyck paths with no UUU's and no DDD's of semilength n and having k UUDUDD's (0&lt;=k&lt;=floor(n/3); U=(1,1), D=(1,-1)).
 * @author Gregory Morse
 */
public class A162984 extends DyckPathPatternTriangle {

  /** Construct the sequence. */
  public A162984() {
    super(0, "UUDUDD", 0, 3, -1, Mode.SHORT_RUNS);
  }
}
