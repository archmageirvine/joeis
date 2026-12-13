package irvine.oeis.a351;

import irvine.oeis.FilterSequence;
import irvine.oeis.a000.A000027;

/**
 * A351552
 * @author Gregory Morse
 */
public class A351552 extends FilterSequence {

  /** Construct the sequence. */
  public A351552() {
    super(1, new A000027(), n -> n.mod(A351546.coprimePart(n)).isZero());
  }
}
