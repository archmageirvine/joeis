package irvine.oeis.a358;

import irvine.oeis.games.PlatonicPaths;

/**
 * A358960 Number of directed Hamiltonian paths of the Platonic graphs (in the order of tetrahedral, cubical, octahedral, dodecahedral, and icosahedral graph).
 * @author Georg Fischer
 */
public class A358960 extends PlatonicPaths {

  /** Construct the sequence. */
  public A358960() {
    super(Statistic.DIRECTED_HAMILTONIAN_PATHS);
  }
}
