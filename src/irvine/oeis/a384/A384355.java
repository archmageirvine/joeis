package irvine.oeis.a384;

import irvine.oeis.ca.ElementaryTriangularAutomaton;

/**
 * A384355 Population of elementary triangular automaton rule 58 at generation n, starting from a lone 1 cell at generation 0.
 * @author Gregory Morse
 */
public class A384355 extends ElementaryTriangularAutomaton {

  /** Construct the sequence. */
  public A384355() {
    super(58, Output.POPULATION);
  }
}
