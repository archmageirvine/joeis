package irvine.oeis.a382;

import irvine.oeis.ca.ElementaryTriangularAutomaton;

/**
 * A382972 Second center column of elementary triangular automaton rule 146, starting from a lone 1 cell.
 * @author Gregory Morse
 */
public class A382972 extends ElementaryTriangularAutomaton {

  /** Construct the sequence. */
  public A382972() {
    super(146, Output.NEIGHBOR);
  }
}
