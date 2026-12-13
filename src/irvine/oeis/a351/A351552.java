package irvine.oeis.a351;

import irvine.oeis.FilterSequence;
import irvine.oeis.a000.A000027;

/**
 * A351552 Numbers k for which A351546(k) divides k, where A351546(n) is the largest unitary divisor of sigma(n) such that none of its prime factors divide A003961(n).
 * @author Gregory Morse
 */
public class A351552 extends FilterSequence {

  /** Construct the sequence. */
  public A351552() {
    super(1, new A000027(), n -> n.mod(A351546.coprimePart(n)).isZero());
  }
}
