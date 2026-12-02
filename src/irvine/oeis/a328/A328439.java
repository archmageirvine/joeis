package irvine.oeis.a328;

import irvine.oeis.InversionSequencePatterns;

/**
 * A328439 Number of inversion sequences of length n avoiding the consecutive pattern 011.
 * @author Gregory Morse
 */
public class A328439 extends InversionSequencePatterns {

  /** Construct the sequence. */
  public A328439() {
    super(Relation.LESS, Relation.EQUAL);
  }
}
