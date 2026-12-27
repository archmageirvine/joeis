package irvine.oeis.a036;

import irvine.oeis.graph.SiteClusterSeries;

/**
 * A036402 Coefficients of cluster series for site percolation problem on simple cubic lattice with 1st, 2nd and 3rd neighbor bonds.
 * @author Gregory Morse
 */
public class A036402 extends SiteClusterSeries {

  /** Construct the sequence. */
  public A036402() {
    super(Grid.CUBIC, d -> d == 1 || d == 2 || d == 3);
  }
}
