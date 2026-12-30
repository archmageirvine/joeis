package irvine.oeis.a249;

import irvine.oeis.RecordPositionSequence;

/**
 * A249340 Position of the first occurrence of n-th noncomposite number, A008578(n), in A249336; positions of records in A249338.
 * @author Gregory Morse
 */
public class A249340 extends RecordPositionSequence {

  /** Construct the sequence. */
  public A249340() {
    super(1, 1, new A249338());
  }
}
