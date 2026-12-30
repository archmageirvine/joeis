package irvine.oeis.a173;

import irvine.oeis.FilterNumberSequence;

/**
 * A173025 Numbers whose binary representation contains no isolated digits "11".
 * @author Gregory Morse
 */
public class A173025 extends FilterNumberSequence {

  private static boolean hasPair(final long k) {
    // Pad the end runs with zeros to detect exactly two consecutive ones.
    return ("0" + Long.toBinaryString(k) + "0").contains("0110");
  }

  /**
   * Construct the sequence.
   * @param include select numbers containing an isolated pair
   */
  protected A173025(final boolean include) {
    super(1, 0, k -> hasPair(k) == include);
  }

  /** Construct the sequence. */
  public A173025() {
    this(false);
  }
}
