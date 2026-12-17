package irvine.oeis.a383;

import irvine.oeis.ca.ElementaryTriangularAutomaton;

/**
 * A383416 Population of elementary triangular automaton rule 186 at generation n, starting from a lone 1 cell at generation 0.
 * @author Gregory Morse
 */
public class A383416 extends ElementaryTriangularAutomaton {

  /** Construct the sequence. */
  public A383416() {
    super(186, Output.POPULATION);
  }
}
