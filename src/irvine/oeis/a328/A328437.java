package irvine.oeis.a328;

import irvine.oeis.InversionSequencePatterns;

/**
 * A328437 Number of inversion sequences of length n avoiding the consecutive pattern 001.
 * @author Gregory Morse
 */
public class A328437 extends InversionSequencePatterns {

  /** Construct the sequence. */
  public A328437() {
    super(Relation.EQUAL, Relation.LESS);
  }
}
