package irvine.oeis.a036;

import irvine.oeis.graph.SiteClusterSeries;

/**
 * A036398 Coefficients of cluster series for site percolation problem on square lattice with 1st, 2nd and 3rd neighbor bonds.
 * @author Gregory Morse
 */
public class A036398 extends SiteClusterSeries {

  /** Construct the sequence. */
  public A036398() {
    super(Grid.SQUARE, d -> d == 1 || d == 2 || d == 4);
  }
}
