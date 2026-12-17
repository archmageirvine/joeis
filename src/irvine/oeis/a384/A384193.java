package irvine.oeis.a384;

import irvine.oeis.ca.ElementaryTriangularAutomaton;

/**
 * A384193 Slice of elementary triangular automaton rule 210, starting from a lone 1 cell.
 * @author Gregory Morse
 */
public class A384193 extends ElementaryTriangularAutomaton {

  /** Construct the sequence. */
  public A384193() {
    super(210, Output.SLICE);
  }
}
