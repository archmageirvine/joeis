package irvine.oeis.a096;

import irvine.oeis.transform.MultiTransformSequence;

/**
 * A096499 Difference between prime following and prime preceding n-th repunit.
 * @author Gregory Morse
 */
public class A096499 extends MultiTransformSequence {
  /** Construct the sequence. */
  public A096499() {
    super(2, MultiTransformSequence.SUB, "", new A096497(), new A096498());
  }
}
