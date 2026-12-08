package irvine.oeis.a137;

import irvine.oeis.BarredPatternPrefixSequence;

/**
 * A137550 Number of permutations in S_n avoiding 31{bar 5}{bar 4}2 (i.e., every occurrence of 312 is contained in an occurrence of a 31542).
 * an occurrence of a 31542).
 * @author Gregory Morse
 */
public class A137550 extends BarredPatternPrefixSequence {

  /** Construct the sequence. */
  public A137550() {
    super(Scheme.BARRED_31542);
  }
}
