package irvine.oeis.a230;

import irvine.oeis.FilterPositionSequence;
import irvine.oeis.a062.A062756;

/**
 * A230597 Numbers n such that (the binary weight of n) = (the ternary weight of n).
 * @author Gregory Morse
 */
public class A230597 extends FilterPositionSequence {

  /** Construct the sequence. */
  public A230597() {
    super(1, 0, new A062756(), (k, n) -> n.intValueExact() == Integer.bitCount(k));
  }
}
