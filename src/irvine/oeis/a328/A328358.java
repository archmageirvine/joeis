package irvine.oeis.a328;

import irvine.oeis.InversionSequencePatterns;

/**
 * A328358 Number of inversion sequences of length n avoiding the consecutive patterns 012, 021, 010, 120.
 * @author Gregory Morse
 */
public class A328358 extends InversionSequencePatterns {

  /** Construct the sequence. */
  public A328358() {
    super(Relation.LESS, Relation.NOT_EQUAL);
  }
}
