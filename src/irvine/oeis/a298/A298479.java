package irvine.oeis.a298;

import irvine.oeis.MatulaDegreeSequence;

/**
 * A298479 Matula-Goebel numbers of rooted trees in which all positive outdegrees are different.
 * @author Gregory Morse
 */
public class A298479 extends MatulaDegreeSequence {

  /** Construct the sequence. */
  public A298479() {
    super(Restriction.DISTINCT);
  }
}
