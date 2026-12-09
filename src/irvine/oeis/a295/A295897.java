package irvine.oeis.a295;

import irvine.oeis.a003.A003714;
import irvine.oeis.transform.SimpleTransformSequence;

/**
 * A295897 Numbers in whose binary expansion there are no 1-runs of odd length followed by a 0 to their right.
 * @author Gregory Morse
 */
public class A295897 extends SimpleTransformSequence {

  /** Construct the sequence. */
  public A295897() {
    super(1, new A003714(), k -> k.xor(k.shiftRight(1)));
  }
}
