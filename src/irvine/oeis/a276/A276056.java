package irvine.oeis.a276;

import irvine.oeis.a275.A275438;

/**
 * A276056 Triangle read by rows: T(n,k) is the number of compositions of n with parts in {1,3} and having asymmetry degree equal to k, (n&gt;=0; 0&lt;=k&lt;=floor(n/4)).
 * @author Gregory Morse
 */
public class A276056 extends A275438 {

  /** Construct the sequence. */
  public A276056() {
    super(k -> k == 1 || k == 3, 4);
  }
}
