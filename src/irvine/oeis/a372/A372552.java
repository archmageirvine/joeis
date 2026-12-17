package irvine.oeis.a372;

import irvine.oeis.ca.ElementaryTriangularAutomaton;

/**
 * A372552 Center column of elementary triangular automaton rule 94, starting from a lone 1 cell.
 * @author Gregory Morse
 */
public class A372552 extends ElementaryTriangularAutomaton {

  /** Construct the sequence. */
  public A372552() {
    super(94, Output.CENTER);
  }
}
