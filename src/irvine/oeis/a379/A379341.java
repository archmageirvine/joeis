package irvine.oeis.a379;

import irvine.oeis.ca.ElementaryTriangularAutomaton;

/**
 * A379341 Population of elementary triangular automaton rule 50 at generation n, starting from a lone 1 cell at generation 0.
 * @author Gregory Morse
 */
public class A379341 extends ElementaryTriangularAutomaton {

  /** Construct the sequence. */
  public A379341() {
    super(50, Output.POPULATION);
  }
}
