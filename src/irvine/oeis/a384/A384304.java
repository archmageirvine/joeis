package irvine.oeis.a384;

import irvine.oeis.ca.ElementaryTriangularAutomaton;

/**
 * A384304 Population of elementary triangular automaton rule 86 at generation n, starting from a lone 1 cell at generation 0.
 * @author Gregory Morse
 */
public class A384304 extends ElementaryTriangularAutomaton {

  /** Construct the sequence. */
  public A384304() {
    super(86, Output.POPULATION);
  }
}
