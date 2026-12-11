package irvine.oeis.a114;

import irvine.oeis.base.DyckPathPatternTriangle;

/**
 * A114492 Triangle read by rows: T(n,k) is the number of Dyck paths of semilength n and having k DDUU's, where U=(1,1), D=(1,-1) (0&lt;=k&lt;=floor(n/2)-1 for n&gt;=2).
 * @author Gregory Morse
 */
public class A114492 extends DyckPathPatternTriangle {

  /** Construct the sequence. */
  public A114492() {
    super("DDUU", 2, 2);
  }
}
