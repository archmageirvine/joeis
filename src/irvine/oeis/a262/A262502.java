package irvine.oeis.a262;

import irvine.oeis.RecordPositionSequence;
import irvine.oeis.a261.A261104;

/**
 * A262502 a(n) = least k such that A261104(k) = n; positions of records in A261104.
 * @author Gregory Morse
 */
public class A262502 extends RecordPositionSequence {

  /** Construct the sequence. */
  public A262502() {
    super(0, 0, new A261104());
  }
}
