package irvine.oeis.a253;

import irvine.oeis.ca.AlternatingBackgroundFiveNeighbor2DAutomaton;

/**
 * A253079 a(n) = if n is even, number of ON cells at stage n of two-dimensional 5-neighbor outer totalistic cellular automaton defined by "Rule 489" or if n is odd, number of OFF cells.
 * @author Gregory Morse
 */
public class A253079 extends AlternatingBackgroundFiveNeighbor2DAutomaton {

  /** Construct the sequence. */
  public A253079() {
    super(0, 489, false);
  }
}
