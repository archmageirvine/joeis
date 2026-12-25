package irvine.oeis.a358;

import irvine.oeis.triangle.FareyDiagramLines;

/**
 * A358305 Triangle read by rows: T(n,k) (n&gt;=0, 0 &lt;= k &lt;= n) = number of decreasing lines defining the Farey diagram Farey(n,k) of order (n,k).
 * @author Gregory Morse
 */
public class A358305 extends FareyDiagramLines {
  /** Construct the sequence. */
  public A358305() {
    super(false, true);
  }
}
