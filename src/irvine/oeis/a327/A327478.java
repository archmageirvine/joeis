package irvine.oeis.a327;

import irvine.oeis.FilterPositionSequence;
import irvine.oeis.a029.A029931;

/**
 * A327478 Numbers whose average binary index is also a binary index.
 * @author Gregory Morse
 */
public class A327478 extends FilterPositionSequence {

  /** Construct the sequence. */
  public A327478() {
    super(1, 1, new A029931().skip(), (n, v) -> v.mod(Integer.bitCount(n)) == 0 && (n & (1 << (v.intValueExact() / Integer.bitCount(n) - 1))) != 0);
  }
}
