package irvine.oeis.a175;

import irvine.oeis.FilterPositionSequence;
import irvine.oeis.a093.A093653;

/**
 * A175524 A000120-deficient numbers.
 * @author Gregory Morse
 */
public class A175524 extends FilterPositionSequence {

  /** Construct the sequence. */
  public A175524() {
    super(1, 1, new A093653(), (k, n) -> n.compareTo(2L * Integer.bitCount(k)) < 0);
  }
}
