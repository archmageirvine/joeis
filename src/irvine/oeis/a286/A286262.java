package irvine.oeis.a286;

import irvine.oeis.FilterSequence;
import irvine.oeis.a001.A001477;

/**
 * A286262 Numbers whose binary expansion is a cubefree string.
 * @author Gregory Morse
 */
public class A286262 extends FilterSequence {

  /** Construct the sequence. */
  public A286262() {
    super(1, new A001477(), t -> !A286261.hasCube(t));
  }
}
