package irvine.oeis.a386;

import irvine.oeis.gf.MinimumLetterMultiplicity;

/**
 * A386255 Number of words of length n over an infinite alphabet such that for any letter k appearing within a word the letter k appears at least k times and exactly one of each kind of letter is marked.
 * @author Gregory Morse
 */
public class A386255 extends MinimumLetterMultiplicity {

  /** Construct the sequence. */
  public A386255() {
    super(Mode.MARK);
  }
}
