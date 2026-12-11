package irvine.oeis.a114;

import irvine.oeis.base.DyckPathPatternTriangle;

/**
 * A114848 Triangle read by rows T(n,k) = the number of Dyck paths of semilength n with k UUDDU's, 0&lt;=k&lt;=[(n-1)/2].
 * @author Gregory Morse
 */
public class A114848 extends DyckPathPatternTriangle {

  /** Construct the sequence. */
  public A114848() {
    super("UUDDU", 1, 2);
  }
}
