package irvine.oeis.a249;

import irvine.oeis.RecordPositionSequence;

/**
 * A249342 Position of the first occurrence of n-th noncomposite number, A008578(n), in A249337; positions of records in A249072.
 * @author Gregory Morse
 */
public class A249342 extends RecordPositionSequence {

  /** Construct the sequence. */
  public A249342() {
    super(1, 1, new A249072());
  }
}
