package irvine.oeis;

import irvine.oeis.a000.A000027;

/**
 * Positive integers sharing a digit with their specified multiple.
 * @author Gregory Morse
 */
public class CommonDigitMultipleSequence extends FilterSequence {

  /**
   * Construct the sequence.
   * @param multiplier the factor for the second integer
   */
  protected CommonDigitMultipleSequence(final int multiplier) {
    super(new A000027(), n -> {
      final String multiple = n.multiply(multiplier).toString();
      return n.toString().chars().anyMatch(d -> multiple.indexOf(d) >= 0);
    });
  }
}
