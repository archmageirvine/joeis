package irvine.oeis.a384;

import irvine.oeis.ca.ElementaryTriangularAutomaton;

/**
 * A384188 Population of elementary triangular automaton rule 178 at generation n, starting from a lone 1 cell at generation 0.
 * @author Gregory Morse
 */
public class A384188 extends ElementaryTriangularAutomaton {

  /** Construct the sequence. */
  public A384188() {
    super(178, Output.POPULATION);
  }
}
