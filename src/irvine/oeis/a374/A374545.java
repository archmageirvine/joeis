package irvine.oeis.a374;

import irvine.oeis.InversionSequenceUniqueMaximum;

/**
 * A374545 Number of length n inversion sequences avoiding the patterns 100 and 101.
 * @author Gregory Morse
 */
public class A374545 extends InversionSequenceUniqueMaximum {

  /** Construct the sequence. */
  public A374545() {
    super(Pattern.P100_101);
  }
}
