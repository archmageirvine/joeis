package irvine.oeis.a268;

import irvine.oeis.games.PlatonicPaths;

/**
 * A268283 Number of distinct directed Hamiltonian cycles of the Platonic graphs (in the order of tetrahedral, cubical, octahedral, dodecahedral, and icosahedral graph).
 * @author Georg Fischer
 */
public class A268283 extends PlatonicPaths {

  /** Construct the sequence. */
  public A268283() {
    super(Statistic.DIRECTED_HAMILTONIAN_CYCLES);
  }
}
