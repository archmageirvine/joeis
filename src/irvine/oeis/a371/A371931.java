package irvine.oeis.a371;

import irvine.oeis.ca.ElementaryTriangularAutomaton;

/**
 * A371931 Center column of elementary triangular automaton rule 62, starting from a lone 1 cell.
 * @author Gregory Morse
 */
public class A371931 extends ElementaryTriangularAutomaton {

  /** Construct the sequence. */
  public A371931() {
    super(62, Output.CENTER);
  }
}
