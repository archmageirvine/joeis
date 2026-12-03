package irvine.oeis.a296;

import irvine.math.z.Z;
import irvine.oeis.cons.ComplementaryRatioSumSequence;

/**
 * A296433 Decimal expansion of ratio-sum for A296288; see Comments.
 * @author Gregory Morse
 */
public class A296433 extends ComplementaryRatioSumSequence {

  /** Construct the sequence. */
  public A296433() {
    super(1, 1, 1, 2, new int[] {3, 4},
      (n, b) -> Z.valueOf(n).multiply(b.apply(n - 1)));
  }
}
