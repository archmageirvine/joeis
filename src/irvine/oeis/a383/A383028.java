package irvine.oeis.a383;

import irvine.oeis.ca.ElementaryTriangularAutomaton;

/**
 * A383028 Third center column of elementary triangular automaton rule 146, starting from a lone 1 cell.
 * @author Gregory Morse
 */
public class A383028 extends ElementaryTriangularAutomaton {

  /** Construct the sequence. */
  public A383028() {
    super(146, Output.SECOND_NEIGHBOR);
  }
}
