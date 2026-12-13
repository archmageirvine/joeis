package irvine.oeis.a163;

import irvine.oeis.triangle.RowSumSequence;

/**
 * A163342 Row sums of A163334 and A163336.
 * @author Gregory Morse
 */
public class A163342 extends RowSumSequence {

  /** Construct the sequence. */
  public A163342() {
    super(new A163334());
  }
}
