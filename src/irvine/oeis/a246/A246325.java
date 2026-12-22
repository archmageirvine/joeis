package irvine.oeis.a246;

import irvine.oeis.ca.AlternatingBackgroundFiveNeighbor2DAutomaton;

/**
 * A246325 Total number of ON cells at stage 2n of two-dimensional 5-neighbor outer totalistic cellular automaton defined by "Rule 453".
 * @author Gregory Morse
 */
public class A246325 extends AlternatingBackgroundFiveNeighbor2DAutomaton {

  /** Construct the sequence. */
  public A246325() {
    super(0, 453, true);
  }
}
