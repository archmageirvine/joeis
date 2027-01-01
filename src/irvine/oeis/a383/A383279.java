package irvine.oeis.a383;

import irvine.math.function.Functions;
import irvine.oeis.transform.SimpleTransformSequence;

/**
 * A383279 The unique solution to x * A034444(x) = A383276(n).
 * @author Gregory Morse
 */
public class A383279 extends SimpleTransformSequence {

  /** Construct the sequence. */
  public A383279() {
    super(1, new A383276(), m -> {
      final int r = Functions.OMEGA.i(m.makeOdd());
      return m.shiftRight(m.getLowestSetBit() == r ? r : r + 1);
    });
  }
}
