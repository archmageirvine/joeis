package irvine.oeis.a143;

import irvine.oeis.triangle.MarkedPlaneTreeRows;

/**
 * A143362 Triangle read by rows: T(n,k) is the number of ordered trees with n edges and k protected vertices (0&lt;=k&lt;=n-1). A protected vertex in an ordered tree is a vertex at least 2 edges away from its leaf descendants.
 * @author Gregory Morse
 */
public class A143362 extends MarkedPlaneTreeRows {

  /** Construct the sequence. */
  public A143362() {
    super(1, 0, n -> n - 1, Mark.PROTECTED);
  }
}
