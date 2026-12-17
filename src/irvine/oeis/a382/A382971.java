package irvine.oeis.a382;

import irvine.oeis.ca.ElementaryTriangularAutomaton;

/**
 * A382971 Population of elementary triangular automaton rule 146 at generation n, starting from a lone 1 cell at generation 0.
 * @author Gregory Morse
 */
public class A382971 extends ElementaryTriangularAutomaton {

  /** Construct the sequence. */
  public A382971() {
    super(146, Output.POPULATION);
  }
}
