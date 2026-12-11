package irvine.oeis.a298;

import irvine.oeis.MatulaDegreeSequence;

/**
 * A298424 Matula-Goebel numbers of rooted trees in which all positive outdegrees are the same.
 * @author Gregory Morse
 */
public class A298424 extends MatulaDegreeSequence {

  /** Construct the sequence. */
  public A298424() {
    super(Restriction.UNIFORM);
  }
}
