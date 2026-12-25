package irvine.oeis.a135;

import irvine.oeis.a254.A254051;
import irvine.oeis.transform.SimpleTransformSequence;

/**
 * A135765 Distribute the odd numbers in columns based on the occurrence of "3" in each prime factorization; square array A(row, col) = 3^(row-1) * A007310(col), read by antidiagonals A(1,1), A(1,2), A(2,1), A(1,3), A(2,2), A(3,1), ...
 * @author Gregory Morse
 */
public class A135765 extends SimpleTransformSequence {

  /** Construct the sequence. */
  public A135765() {
    super(1, new A254051(), v -> v.multiply(2).subtract(1));
  }
}
