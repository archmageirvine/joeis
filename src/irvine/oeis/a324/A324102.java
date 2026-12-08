package irvine.oeis.a324;

import irvine.oeis.FilterPositionSequence;

/**
 * A324102 Numbers whose "unary-binary encoded prime factorization" (A156552) is A000120-deficient.
 * @author Gregory Morse
 */
public class A324102 extends FilterPositionSequence {

  /** Construct the sequence. */
  public A324102() {
    super(1, 2, new A324100(), v -> v.signum() < 0);
  }
}
