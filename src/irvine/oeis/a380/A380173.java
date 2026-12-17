package irvine.oeis.a380;

import irvine.oeis.ca.ElementaryTriangularAutomaton;

/**
 * A380173 Third center column of elementary triangular automaton rule 54, starting from a lone 1 cell.
 * @author Gregory Morse
 */
public class A380173 extends ElementaryTriangularAutomaton {

  /** Construct the sequence. */
  public A380173() {
    super(54, Output.SECOND_NEIGHBOR);
  }
}
