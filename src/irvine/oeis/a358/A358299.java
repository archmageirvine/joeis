package irvine.oeis.a358;

import irvine.oeis.triangle.FareyDiagramLines;

/**
 * A358299 Triangle read by antidiagonals: T(n,k) (n&gt;=0, 0 &lt;= k &lt;= n) = number of lines defining the Farey diagram of order (n,k).
 * @author Gregory Morse
 */
public class A358299 extends FareyDiagramLines {
  /** Construct the sequence. */
  public A358299() {
    super(false, false);
  }
}
