package irvine.oeis.a374;

import irvine.oeis.InversionSequenceFirstMaximum;

/**
 * A374550 Number of length n inversion sequences avoiding the patterns 120 and 201.
 * @author Gregory Morse
 */
public class A374550 extends InversionSequenceFirstMaximum {

  /** Construct the sequence. */
  public A374550() {
    super(Mode.P201);
  }
}
