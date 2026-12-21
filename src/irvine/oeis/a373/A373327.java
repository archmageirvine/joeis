package irvine.oeis.a373;

import irvine.oeis.RecordSequence;
import irvine.oeis.a064.A064784;

/**
 * A373327 Records of A064784.
 * @author Gregory Morse
 */
public class A373327 extends RecordSequence {

  /** Construct the sequence. */
  public A373327() {
    super(1, new A064784(), false);
  }
}
