package irvine.oeis.a192;

import irvine.oeis.a180.A180566;

/**
 * A192017 Triangle read by rows: T(n,k) is the number of unordered pairs of nodes at distance k in the Fibonacci tree of order n (1&lt;=k&lt;=n; entries in row n are the coefficients of the corresponding Wiener polynomial).
 * @author Gregory Morse
 */
public class A192017 extends A180566 {

  /** Construct the sequence. */
  public A192017() {
    super(1, false, false);
  }
}
