package irvine.oeis.a358;

import irvine.oeis.games.PlatonicPaths;

/**
 * A358999 Number of undirected cycles of the Platonic graphs (in the order of tetrahedral, cubical, octahedral, dodecahedral, and icosahedral graph).
 * @author Georg Fischer
 */
public class A358999 extends PlatonicPaths {

  /** Construct the sequence. */
  public A358999() {
    super(Statistic.CYCLES);
  }
}
