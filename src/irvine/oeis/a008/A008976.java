package irvine.oeis.a008;

import irvine.oeis.a001.A001034;
import irvine.oeis.transform.SimpleTransformSequence;

/**
 * A008976 Orders of non-cyclic simple groups (divided by 4).
 * @author Gregory Morse
 */
public class A008976 extends SimpleTransformSequence {

  /** Construct the sequence. */
  public A008976() {
    super(1, new A001034(), k -> k.shiftRight(2));
  }
}
