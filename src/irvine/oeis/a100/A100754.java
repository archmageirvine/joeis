package irvine.oeis.a100;

import irvine.oeis.base.DyckPathPattern.Mode;
import irvine.oeis.base.DyckPathPatternTriangle;

/**
 * A100754 Triangle read by rows: T(n, k) = number of hill-free Dyck paths (i.e., no peaks at height 1) of semilength n and having k peaks.
 * @author Gregory Morse
 */
public class A100754 extends DyckPathPatternTriangle {

  /** Construct the sequence. */
  public A100754() {
    super(2, "UD", 1, 1, 1, h -> true, Mode.HILL_FREE);
  }
}
