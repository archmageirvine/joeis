package irvine.oeis.a383;

import irvine.oeis.ca.ElementaryTriangularAutomaton;

/**
 * A383417 Population of elementary triangular automaton rule 2 at generation n, starting from a lone 1 cell at generation 0.
 * @author Gregory Morse
 */
public class A383417 extends ElementaryTriangularAutomaton {

  /** Construct the sequence. */
  public A383417() {
    super(2, Output.POPULATION);
  }
}
