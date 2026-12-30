package irvine.oeis.a276;

import irvine.oeis.a239.A239943;
import irvine.oeis.transform.SimpleTransformSequence;

/**
 * A276375 Numbers n such that A240024(n + 1) = A002808(n).
 * @author Gregory Morse
 */
public class A276375 extends SimpleTransformSequence {

  /** Construct the sequence. */
  public A276375() {
    super(1, new A239943().skip(), t -> t.subtract(1));
  }
}
