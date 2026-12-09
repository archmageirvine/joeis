package irvine.oeis.a342;

import irvine.math.z.Z;
import irvine.oeis.a001.A001477;
import irvine.oeis.transform.SimpleTransformSequence;

/**
 * A342410 The binary expansion of a(n) corresponds to that of n where all the 1's have been replaced by 0's except in the last run of 1's.
 * @author Gregory Morse
 */
public class A342410 extends SimpleTransformSequence {

  /** Construct the sequence. */
  public A342410() {
    super(0, new A001477(), A342410::lastRun);
  }

  private static Z lastRun(final Z n) {
    if (n.isZero()) {
      return Z.ZERO;
    }
    final int trailing = n.getLowestSetBit();
    final int length = n.shiftRight(trailing).add(1).getLowestSetBit();
    return Z.ONE.shiftLeft(length).subtract(1).shiftLeft(trailing);
  }
}
