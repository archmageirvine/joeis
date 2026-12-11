package irvine.oeis.a298;

import irvine.oeis.MatulaDegreeSequence;

/**
 * A298120 Matula-Goebel numbers of rooted trees in which all positive outdegrees are odd.
 * @author Gregory Morse
 */
public class A298120 extends MatulaDegreeSequence {

  /** Construct the sequence. */
  public A298120() {
    super(Restriction.ODD);
  }
}
