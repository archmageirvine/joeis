package irvine.oeis.a372;

import irvine.oeis.ca.ElementaryTriangularAutomaton;

/**
 * A372581 Population of elementary triangular automaton rule 210 at generation n, starting from a lone 1 cell at generation 0.
 * @author Gregory Morse
 */
public class A372581 extends ElementaryTriangularAutomaton {

  /** Construct the sequence. */
  public A372581() {
    super(210, Output.POPULATION);
  }
}
