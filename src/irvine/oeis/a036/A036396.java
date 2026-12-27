package irvine.oeis.a036;

import irvine.oeis.graph.SiteClusterSeries;

/**
 * A036396 Coefficients of cluster series for site percolation problem on simple cubic lattice with 1st and 2nd neighbor bonds.
 * @author Gregory Morse
 */
public class A036396 extends SiteClusterSeries {

  /** Construct the sequence. */
  public A036396() {
    super(Grid.CUBIC, d -> d == 1 || d == 2);
  }
}
