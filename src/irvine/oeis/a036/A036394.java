package irvine.oeis.a036;

import irvine.oeis.graph.SiteClusterSeries;

/**
 * A036394 Coefficients of cluster series for site percolation problem on f.c.c. lattice with 1st and 2nd neighbor bonds.
 * @author Gregory Morse
 */
public class A036394 extends SiteClusterSeries {

  /** Construct the sequence. */
  public A036394() {
    super(Grid.CUBIC, d -> d == 2 || d == 4);
  }
}
