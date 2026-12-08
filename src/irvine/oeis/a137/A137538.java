package irvine.oeis.a137;

import irvine.oeis.BarredPatternPrefixSequence;

/**
 * A137538 Number of permutations in S_n avoiding 25{bar 1}34 (i.e., every occurrence of 2534 is contained in an occurrence of a 25134).
 * occurrence of a 25134).
 * @author Gregory Morse
 */
public class A137538 extends BarredPatternPrefixSequence {

  /** Construct the sequence. */
  public A137538() {
    super(Scheme.BARRED_25134);
  }
}
