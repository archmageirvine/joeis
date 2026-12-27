package irvine.oeis.a276;

import irvine.oeis.a275.A275438;

/**
 * A276053 Triangle read by rows: T(n,k) is the number of compositions of n with parts in {1,2,4,6,8,10,...} and having asymmetry degree equal to k (n&gt;=0; 0&lt;=k&lt;=floor(n/3)).
 * @author Gregory Morse
 */
public class A276053 extends A275438 {

  /** Construct the sequence. */
  public A276053() {
    super(k -> k == 1 || k % 2 == 0, 3);
  }
}
