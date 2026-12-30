package irvine.oeis.a327;

import irvine.oeis.a001.A001044;
import irvine.oeis.triangle.LabeledComponentTriangle;

/**
 * A327547 Triangular array read by rows: T(n,k) is the number of ordered pairs of n-permutations that generate a group with exactly k orbits, 0 &lt;= k &lt;= n, n &gt;= 0.
 * @author Gregory Morse
 */
public class A327547 extends LabeledComponentTriangle {

  /** Construct the sequence. */
  public A327547() {
    super(0, 1, connected(new A001044()));
  }
}
