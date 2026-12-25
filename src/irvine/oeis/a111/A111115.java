package irvine.oeis.a111;

import irvine.oeis.DifferenceSequence;
import irvine.oeis.RecordSequence;
import irvine.oeis.a051.A051484;

/**
 * A111115 First differences of A051484, namely A111104, that are greater than any previous difference.
 * @author Gregory Morse
 */
public class A111115 extends RecordSequence {
  /** Construct the sequence. */
  public A111115() {
    super(1, new DifferenceSequence(1, new A051484()), false);
  }
}
