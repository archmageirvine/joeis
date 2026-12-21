package irvine.oeis.a091;

import irvine.oeis.base.DyckPathPattern;
import irvine.oeis.base.DyckPathPatternTriangle;

/**
 * A091867 Triangle read by rows: T(n,k) = number of Dyck paths of semilength n having k peaks at odd height.
 * @author Gregory Morse
 */
public class A091867 extends DyckPathPatternTriangle {

  /** Construct the sequence. */
  public A091867() {
    super(0, "UD", 0, 0, 1, h -> (h & 1) == 0, DyckPathPattern.Mode.DYCK);
  }
}
