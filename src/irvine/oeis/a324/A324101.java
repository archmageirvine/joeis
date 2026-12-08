package irvine.oeis.a324;

import irvine.oeis.FilterPositionSequence;

/**
 * A324101 Numbers whose "unary-binary encoded prime factorization" (A156552) is not A000120-deficient.
 * @author Gregory Morse
 */
public class A324101 extends FilterPositionSequence {

  /** Construct the sequence. */
  public A324101() {
    super(1, 2, new A324100(), v -> v.signum() >= 0);
  }
}
