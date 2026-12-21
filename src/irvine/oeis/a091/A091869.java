package irvine.oeis.a091;

import irvine.oeis.base.DyckPathPattern;
import irvine.oeis.base.DyckPathPatternTriangle;

/**
 * A091869 Triangle read by rows: T(n,k) is the number of Dyck paths of semilength n having k peaks at even height.
 * @author Gregory Morse
 */
public class A091869 extends DyckPathPatternTriangle {

  /** Construct the sequence. */
  public A091869() {
    super(1, "UD", 0, 1, 1, h -> (h & 1) == 1, DyckPathPattern.Mode.DYCK);
  }
}
