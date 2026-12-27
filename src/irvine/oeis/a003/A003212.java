package irvine.oeis.a003;

import irvine.oeis.graph.SiteClusterSeries;

/**
 * A003212 Cluster series for diamond.
 * @author Gregory Morse
 */
public class A003212 extends SiteClusterSeries {

  /** Construct the sequence. */
  public A003212() {
    super(Grid.DIAMOND, d -> d == 3);
  }
}
