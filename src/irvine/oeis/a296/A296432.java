package irvine.oeis.a296;

import irvine.math.z.Z;
import irvine.oeis.cons.ComplementaryRatioSumSequence;

/**
 * A296432 Decimal expansion of ratio-sum for A296284; see Comments.
 * @author Gregory Morse
 */
public class A296432 extends ComplementaryRatioSumSequence {

  /** Construct the sequence. */
  public A296432() {
    super(1, 1, 1, 2, new int[] {3},
      (n, b) -> Z.valueOf(n).multiply(b.apply(n - 2)));
  }
}
