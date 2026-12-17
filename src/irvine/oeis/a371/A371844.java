package irvine.oeis.a371;

import irvine.oeis.ca.ElementaryTriangularAutomaton;

/**
 * A371844 Center column of elementary triangular automaton rule 37, starting from a lone 1 cell.
 * @author Gregory Morse
 */
public class A371844 extends ElementaryTriangularAutomaton {

  /** Construct the sequence. */
  public A371844() {
    super(37, Output.CENTER);
  }
}
