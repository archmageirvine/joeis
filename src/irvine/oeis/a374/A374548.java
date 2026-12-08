package irvine.oeis.a374;

import irvine.oeis.InversionSequenceFirstMaximum;

/**
 * A374548 Number of length n inversion sequences avoiding the patterns 011 and 120.
 * @author Gregory Morse
 */
public class A374548 extends InversionSequenceFirstMaximum {

  /** Construct the sequence. */
  public A374548() {
    super(Mode.P011);
  }
}
