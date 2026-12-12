package irvine.oeis.a369;

import irvine.oeis.a336.A336070;
import irvine.oeis.transform.PairTransformSequence;

/**
 * A369476 Total number of weak ascents in all length-n weak ascent sequences.
 * @author Gregory Morse
 */
public class A369476 extends PairTransformSequence {

  /** Construct the sequence. */
  public A369476() {
    super(0, new A336070(), new A336070().skip(), (n, u, v) -> v.subtract(u));
  }
}
