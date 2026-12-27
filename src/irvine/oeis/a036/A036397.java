package irvine.oeis.a036;

import irvine.oeis.graph.SiteClusterSeries;

/**
 * A036397 Coefficients of cluster series for site percolation problem on triangular lattice with 1st, 2nd and 3rd neighbor bonds.
 * @author Gregory Morse
 */
public class A036397 extends SiteClusterSeries {

  /** Construct the sequence. */
  public A036397() {
    super(Grid.TRIANGULAR, d -> d == 1 || d == 3 || d == 4);
  }
}
