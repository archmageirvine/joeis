package irvine.oeis.a381;

import irvine.oeis.ca.ElementaryTriangularAutomaton;

/**
 * A381734 Population of elementary triangular automaton rule 190 at generation n, starting from a lone 1 cell at generation 0.
 * @author Gregory Morse
 */
public class A381734 extends ElementaryTriangularAutomaton {

  /** Construct the sequence. */
  public A381734() {
    super(190, Output.POPULATION);
  }
}
