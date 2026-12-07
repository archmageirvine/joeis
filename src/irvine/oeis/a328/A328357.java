package irvine.oeis.a328;

import irvine.oeis.InversionSequencePatterns;

/**
 * A328357 Number of inversion sequences of length n avoiding the consecutive patterns 000, 001, 011, 012.
 * @author Gregory Morse
 */
public class A328357 extends InversionSequencePatterns {

  /** Construct the sequence. */
  public A328357() {
    super(Relation.LESS_EQUAL, Relation.LESS_EQUAL);
  }
}
