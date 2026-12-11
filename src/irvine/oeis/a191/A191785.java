package irvine.oeis.a191;

import irvine.oeis.base.DyckPathPattern.Mode;
import irvine.oeis.base.DyckPathPatternTriangle;

/**
 * A191785 Triangle read by rows: T(n,k) is the number of length n left factors of Dyck paths having k triple-rises (triple-rise = three consecutive (1,1)-steps).
 * @author Gregory Morse
 */
public class A191785 extends DyckPathPatternTriangle {

  /** Construct the sequence. */
  public A191785() {
    super(0, "UUU", 2, 1, -1, Mode.PREFIX);
  }
}
