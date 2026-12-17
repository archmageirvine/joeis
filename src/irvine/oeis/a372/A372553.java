package irvine.oeis.a372;

import irvine.oeis.ca.ElementaryTriangularAutomaton;

/**
 * A372553 Center column of elementary triangular automaton rule 61, starting from a lone 1 cell.
 * @author Gregory Morse
 */
public class A372553 extends ElementaryTriangularAutomaton {

  /** Construct the sequence. */
  public A372553() {
    super(61, Output.CENTER);
  }
}
