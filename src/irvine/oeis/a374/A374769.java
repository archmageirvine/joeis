package irvine.oeis.a374;

import irvine.oeis.ca.ElementaryTriangularAutomaton;

/**
 * A374769 Second center column of elementary triangular automaton rule 45, from a lone 1 cell.
 * @author Gregory Morse
 */
public class A374769 extends ElementaryTriangularAutomaton {

  /** Construct the sequence. */
  public A374769() {
    super(45, Output.NEIGHBOR);
  }
}
