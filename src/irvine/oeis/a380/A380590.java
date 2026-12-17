package irvine.oeis.a380;

import irvine.oeis.ca.ElementaryTriangularAutomaton;

/**
 * A380590 Population of elementary triangular automaton rule 218 at generation n, starting from a lone 1 cell at generation 0.
 * @author Gregory Morse
 */
public class A380590 extends ElementaryTriangularAutomaton {

  /** Construct the sequence. */
  public A380590() {
    super(218, Output.POPULATION);
  }
}
