package irvine.oeis.a276;

import irvine.oeis.a275.A275438;

/**
 * A276062 Triangle read by rows: T(n,k) is the number of compositions of n with parts in {1,4} and having asymmetry degree equal to k (n&gt;=0; 0&lt;=k&lt;=floor(n/4)).
 * @author Gregory Morse
 */
public class A276062 extends A275438 {

  /** Construct the sequence. */
  public A276062() {
    super(k -> k == 1 || k == 4, 5);
  }
}
