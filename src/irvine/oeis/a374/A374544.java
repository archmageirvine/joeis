package irvine.oeis.a374;

import irvine.oeis.InversionSequenceUniqueMaximum;

/**
 * A374544 Number of length n inversion sequences avoiding the patterns 100 and 110.
 * @author Gregory Morse
 */
public class A374544 extends InversionSequenceUniqueMaximum {

  /** Construct the sequence. */
  public A374544() {
    super(Pattern.P100_110);
  }
}
