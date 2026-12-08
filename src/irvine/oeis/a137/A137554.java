package irvine.oeis.a137;

import irvine.oeis.BarredPatternPrefixSequence;

/**
 * A137554 Number of permutations in S_n avoiding {bar 5}{bar 4}132 (i.e., every occurrence of 132 is contained in an occurrence of a 54132).
 * an occurrence of a 54132).
 * @author Gregory Morse
 */
public class A137554 extends BarredPatternPrefixSequence {

  /** Construct the sequence. */
  public A137554() {
    super(Scheme.BARRED_54132);
  }
}
