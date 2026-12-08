package irvine.oeis.a137;

import irvine.oeis.BarredPatternPrefixSequence;

/**
 * A137549 Number of permutations in S_n avoiding 5{bar 1}{bar 2}43 (i.e., every occurrence of 543 is contained in an occurrence of a 51243).
 * an occurrence of a 51243).
 * @author Gregory Morse
 */
public class A137549 extends BarredPatternPrefixSequence {

  /** Construct the sequence. */
  public A137549() {
    super(Scheme.BARRED_51243);
  }
}
