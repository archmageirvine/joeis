package irvine.oeis.a328;

import irvine.oeis.InversionSequencePatterns;

/**
 * A328441 Number of inversion sequences of length n avoiding the consecutive pattern 100.
 * @author Gregory Morse
 */
public class A328441 extends InversionSequencePatterns {

  /** Construct the sequence. */
  public A328441() {
    super(Relation.GREATER, Relation.EQUAL);
  }
}
