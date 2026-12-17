package irvine.oeis.a381;

import irvine.oeis.ca.ElementaryTriangularAutomaton;

/**
 * A381735 Third center column of elementary triangular automaton rule 190, starting from a lone 1 cell.
 * @author Gregory Morse
 */
public class A381735 extends ElementaryTriangularAutomaton {

  /** Construct the sequence. */
  public A381735() {
    super(190, Output.SECOND_NEIGHBOR);
  }
}
