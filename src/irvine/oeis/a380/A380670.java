package irvine.oeis.a380;

import irvine.oeis.ca.ElementaryTriangularAutomaton;

/**
 * A380670 Population of elementary triangular automaton rule 182 at generation n, starting from a lone 1 cell at generation 0.
 * @author Gregory Morse
 */
public class A380670 extends ElementaryTriangularAutomaton {

  /** Construct the sequence. */
  public A380670() {
    super(182, Output.POPULATION);
  }
}
