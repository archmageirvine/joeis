package irvine.oeis.a337;

import irvine.oeis.triangle.OrderColoringGraphArray;

/**
 * A337161 Square array read by antidiagonals:  T(n,k) is the number of simple labeled graphs G with vertex set V(G) = {v_1,...,v_n} along with a (coloring) function C:V(G) -&gt;[k] such that v_i adjacent to v_j implies C(v_i) != C(v_j) and i&lt;j implies C(v_i) &lt;= C(v_j); n&gt;=0, k&gt;=0.
 * @author Gregory Morse
 */
public class A337161 extends OrderColoringGraphArray {
  /** Construct the sequence. */
  public A337161() {
    super(Mode.MONOTONE, false);
  }
}
