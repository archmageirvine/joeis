package irvine.oeis.a384;

import irvine.oeis.ca.ElementaryTriangularAutomaton;

/**
 * A384312 Third center column of elementary triangular automaton rule 86, starting from a lone 1 cell.
 * @author Gregory Morse
 */
public class A384312 extends ElementaryTriangularAutomaton {

  /** Construct the sequence. */
  public A384312() {
    super(86, Output.SECOND_NEIGHBOR);
  }
}
