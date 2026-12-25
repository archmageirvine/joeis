package irvine.oeis.a358;

import irvine.oeis.triangle.FareyDiagramLines;

/**
 * A358298 Array read by antidiagonals: T(n,k) (n&gt;=0, k&gt;=0) = number of lines defining the Farey diagram Farey(n,k) of order (n,k).
 * @author Gregory Morse
 */
public class A358298 extends FareyDiagramLines {
  /** Construct the sequence. */
  public A358298() {
    super(true, false);
  }
}
