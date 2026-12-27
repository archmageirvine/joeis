package irvine.oeis.a276;

import irvine.oeis.a275.A275438;

/**
 * A276060 Triangle read by rows: T(n,k) is the number of compositions of n into parts congruent to 1 mod 3 and having asymmetry degree equal to k (n&gt;=0; 0&lt;=k&lt;=floor(n/5)).
 * @author Gregory Morse
 */
public class A276060 extends A275438 {

  /** Construct the sequence. */
  public A276060() {
    super(k -> k % 3 == 1, 5);
  }
}
