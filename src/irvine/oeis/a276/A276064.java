package irvine.oeis.a276;

import irvine.oeis.a275.A275438;

/**
 * A276064 Triangle read by rows: T(n,k) is the number of compositions of n with parts in {1,5} and having asymmetry degree equal to k (n&gt;=0; 0&lt;=k&lt;=floor(n/6)).
 * @author Gregory Morse
 */
public class A276064 extends A275438 {

  /** Construct the sequence. */
  public A276064() {
    super(k -> k == 1 || k == 5, 6);
  }
}
