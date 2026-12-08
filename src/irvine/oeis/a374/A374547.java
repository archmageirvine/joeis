package irvine.oeis.a374;

import irvine.oeis.InversionSequenceUniqueMaximum;

/**
 * A374547 Number of length n inversion sequences avoiding the patterns 101 and 210.
 * @author Gregory Morse
 */
public class A374547 extends InversionSequenceUniqueMaximum {

  /** Construct the sequence. */
  public A374547() {
    super(Pattern.P101_210);
  }
}
