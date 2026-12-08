package irvine.oeis.a374;

import irvine.oeis.InversionSequenceUniqueMaximum;

/**
 * A374543 Number of length n inversion sequences avoiding the patterns 000 and 201 (or 000 and 210).
 * @author Gregory Morse
 */
public class A374543 extends InversionSequenceUniqueMaximum {

  /** Construct the sequence. */
  public A374543() {
    super(Pattern.P000_201);
  }
}
