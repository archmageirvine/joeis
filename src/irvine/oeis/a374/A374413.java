package irvine.oeis.a374;

import irvine.oeis.ca.ElementaryTriangularAutomaton;

/**
 * A374413 Second center column of elementary triangular automaton rule 210, starting from a lone 1 cell.
 * @author Gregory Morse
 */
public class A374413 extends ElementaryTriangularAutomaton {

  /** Construct the sequence. */
  public A374413() {
    super(210, Output.NEIGHBOR);
  }
}
