package irvine.oeis.a384;

import irvine.oeis.ca.ElementaryTriangularAutomaton;

/**
 * A384151 Population of elementary triangular automaton rule 122 at generation n, starting from a lone 1 cell at generation 0.
 * @author Gregory Morse
 */
public class A384151 extends ElementaryTriangularAutomaton {

  /** Construct the sequence. */
  public A384151() {
    super(122, Output.POPULATION);
  }
}
