package irvine.oeis.a235;

import irvine.math.q.Q;

/**
 * A235125 The rounded sum-connectivity index of the rooted tree with Matula number n (n &gt;= 2).
 * @author Gregory Morse
 */
public class A235125 extends A235123 {

  /** Construct the sequence. */
  public A235125() {
    super(2, (x, y) -> new Q(1, x + y));
  }
}
