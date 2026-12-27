package irvine.oeis.a003;

import irvine.oeis.graph.SiteClusterSeries;

/**
 * A003200 Cluster series for site percolation problem on honeycomb matching lattice (honeycomb structure with 1st, 2nd and 3rd neighbors connected).
 * @author Gregory Morse
 */
public class A003200 extends SiteClusterSeries {

  /** Construct the sequence. */
  public A003200() {
    super(Grid.HONEYCOMB, d -> d == 1 || d == 3 || d == 4);
  }
}
