package irvine.oeis.a383;

import irvine.oeis.ca.ElementaryTriangularAutomaton;

/**
 * A383418 Third center column of elementary triangular automaton rule 2, starting from a lone 1 cell.
 * @author Gregory Morse
 */
public class A383418 extends ElementaryTriangularAutomaton {

  /** Construct the sequence. */
  public A383418() {
    super(2, Output.SECOND_NEIGHBOR);
  }
}
