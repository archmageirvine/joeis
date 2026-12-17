package irvine.oeis.a384;

import irvine.oeis.ca.ElementaryTriangularAutomaton;

/**
 * A384203 Population of elementary triangular automaton rule 250 at generation n, starting from a lone 1 cell at generation 0.
 * @author Gregory Morse
 */
public class A384203 extends ElementaryTriangularAutomaton {

  /** Construct the sequence. */
  public A384203() {
    super(250, Output.POPULATION);
  }
}
