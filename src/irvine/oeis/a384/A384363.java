package irvine.oeis.a384;

import irvine.oeis.ca.ElementaryTriangularAutomaton;

/**
 * A384363 Slice of elementary triangular automaton rule 58, starting from a lone 1 cell.
 * @author Gregory Morse
 */
public class A384363 extends ElementaryTriangularAutomaton {

  /** Construct the sequence. */
  public A384363() {
    super(58, Output.SLICE);
  }
}
