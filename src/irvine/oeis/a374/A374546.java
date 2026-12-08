package irvine.oeis.a374;

import irvine.oeis.InversionSequenceUniqueMaximum;

/**
 * A374546 Number of length n inversion sequences avoiding the patterns 110 and 201.
 * @author Gregory Morse
 */
public class A374546 extends InversionSequenceUniqueMaximum {

  /** Construct the sequence. */
  public A374546() {
    super(Pattern.P110_201);
  }
}
