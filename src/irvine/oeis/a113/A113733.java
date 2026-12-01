package irvine.oeis.a113;

import irvine.oeis.RecordPositionSequence;
import irvine.oeis.a111.A111273;

/**
 * A113733 Where records occur in A111273.
 * @author Gregory Morse
 */
public class A113733 extends RecordPositionSequence {

  /** Construct the sequence. */
  public A113733() {
    super(1, new A111273(), 1, false);
  }
}
