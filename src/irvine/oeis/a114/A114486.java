package irvine.oeis.a114;

import irvine.oeis.base.DyckPathPattern.Mode;
import irvine.oeis.base.DyckPathPatternTriangle;

/**
 * A114486 Triangle read by rows: T(n,k) is the number of Dyck paths of semilength n having k UUDD's starting at level 0; here U=(1,1), D=(1,-1) (0&lt;=k&lt;=floor(n/2)).
 * @author Gregory Morse
 */
public class A114486 extends DyckPathPatternTriangle {

  /** Construct the sequence. */
  public A114486() {
    super(0, "UUDD", 0, 2, 0, Mode.DYCK);
  }
}
