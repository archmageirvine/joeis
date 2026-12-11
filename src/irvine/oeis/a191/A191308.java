package irvine.oeis.a191;

import irvine.oeis.base.DyckPathPattern.Mode;
import irvine.oeis.base.DyckPathPatternTriangle;

/**
 * A191308 Triangle read by rows: T(n,k) is the number of dispersed Dyck paths (i.e., Motzkin paths with no (1,0) steps at positive heights) of length n having k peaks at height &gt;=2.
 * @author Gregory Morse
 */
public class A191308 extends DyckPathPatternTriangle {

  /** Construct the sequence. */
  public A191308() {
    super(0, "UD", 0, 2, 2, h -> h >= 1, Mode.DISPERSED);
  }
}
