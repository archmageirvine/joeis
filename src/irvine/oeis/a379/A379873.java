package irvine.oeis.a379;

import irvine.oeis.FilterSequence;
import irvine.oeis.a377.A377091;

/**
 * A379873 Nonnegative values in A377091, in order of appearance and with offset 0.
 * @author Gregory Morse
 */
public class A379873 extends FilterSequence {

  /** Construct the sequence. */
  public A379873() {
    super(0, new A377091(), k -> k.signum() >= 0);
  }
}
