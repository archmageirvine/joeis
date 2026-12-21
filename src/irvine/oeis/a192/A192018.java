package irvine.oeis.a192;

import irvine.oeis.a180.A180566;

/**
 * A192018 Triangle read by rows: T(n,k) is the number of unordered pairs of nodes at distance k in the binary Fibonacci tree of order n (1&lt;=k&lt;=2n-3; entries in row n are the coefficients of the corresponding Wiener polynomial).
 * @author Gregory Morse
 */
public class A192018 extends A180566 {

  /** Construct the sequence. */
  public A192018() {
    super(2, true, true);
  }
}
