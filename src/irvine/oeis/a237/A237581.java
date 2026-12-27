package irvine.oeis.a237;

import irvine.oeis.a024.A024282;
import irvine.oeis.transform.SimpleTransformSequence;

/**
 * A237581 A024282(n)/2^(n-1).
 * @author Gregory Morse
 */
public class A237581 extends SimpleTransformSequence {

  /** Construct the sequence. */
  public A237581() {
    super(0, new A024282(), (n, v) -> v.shiftRight(n - 1));
  }
}
