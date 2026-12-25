package irvine.oeis.a358;

import irvine.oeis.triangle.FareyDiagramLines;

/**
 * A358304 Array read by antidiagonals: T(n,k) (n&gt;=0, k&gt;=0) = number of decreasing lines defining the Farey diagram Farey(n,k) of order (n,k).
 * @author Gregory Morse
 */
public class A358304 extends FareyDiagramLines {
  /** Construct the sequence. */
  public A358304() {
    super(true, true);
  }
}
