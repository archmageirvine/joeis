package irvine.oeis.a133;

import irvine.oeis.RecordSequence;

/**
 * A133504 Numbers that set records in A133500.
 * @author Gregory Morse
 */
public class A133504 extends RecordSequence {

  /** Construct the sequence. */
  public A133504() {
    super(1, new A133500());
  }
}
