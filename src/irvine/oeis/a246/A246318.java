package irvine.oeis.a246;

import irvine.oeis.ca.AlternatingBackgroundFiveNeighbor2DAutomaton;

/**
 * A246318 Total number of ON cells at stage 2n of two-dimensional 5-neighbor outer totalistic cellular automaton defined by "Rule 451".
 * @author Gregory Morse
 */
public class A246318 extends AlternatingBackgroundFiveNeighbor2DAutomaton {

  /** Construct the sequence. */
  public A246318() {
    super(0, 451, true);
  }
}
