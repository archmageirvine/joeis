package irvine.oeis.a380;

import irvine.oeis.ca.ElementaryTriangularAutomaton;

/**
 * A380172 Second center column of elementary triangular automaton rule 54, starting from a lone 1 cell.
 * @author Gregory Morse
 */
public class A380172 extends ElementaryTriangularAutomaton {

  /** Construct the sequence. */
  public A380172() {
    super(54, Output.NEIGHBOR);
  }
}
