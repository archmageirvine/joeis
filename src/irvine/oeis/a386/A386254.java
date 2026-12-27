package irvine.oeis.a386;

import irvine.oeis.gf.MinimumLetterMultiplicity;

/**
 * A386254 Number of words of length n over an infinite alphabet such that for any letter k appearing within a word the letter k appears at least k times.
 * @author Gregory Morse
 */
public class A386254 extends MinimumLetterMultiplicity {

  /** Construct the sequence. */
  public A386254() {
    super(Mode.PLAIN);
  }
}
