package irvine.oeis.a226;

import irvine.oeis.RecordSequence;
import irvine.oeis.a005.A005185;

/**
 * A226244 Successive record-setters (maxima) in Hofstadter's Q-sequence (A005185).
 * @author Gregory Morse
 */
public class A226244 extends RecordSequence {

  /** Construct the sequence. */
  public A226244() {
    super(1, new A005185());
  }
}
