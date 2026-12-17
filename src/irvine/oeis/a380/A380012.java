package irvine.oeis.a380;

import irvine.oeis.ca.ElementaryTriangularAutomaton;

/**
 * A380012 Population of elementary triangular automaton rule 54 at generation n, starting from a lone 1 cell at generation 0.
 * @author Gregory Morse
 */
public class A380012 extends ElementaryTriangularAutomaton {

  /** Construct the sequence. */
  public A380012() {
    super(54, Output.POPULATION);
  }
}
