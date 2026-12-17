package irvine.oeis.a380;

import irvine.oeis.ca.ElementaryTriangularAutomaton;

/**
 * A380668 Third center column of elementary triangular automaton rule 182, starting from a lone 1 cell.
 * @author Gregory Morse
 */
public class A380668 extends ElementaryTriangularAutomaton {

  /** Construct the sequence. */
  public A380668() {
    super(182, Output.SECOND_NEIGHBOR);
  }
}
