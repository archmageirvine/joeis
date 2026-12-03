package irvine.oeis.a298;

import irvine.math.z.Z;
import irvine.oeis.cons.ComplementaryRatioSumSequence;

/**
 * A298171 Decimal expansion of ratio-sum for A296776; see Comments.
 * @author Gregory Morse
 */
public class A298171 extends ComplementaryRatioSumSequence {

  /** Construct the sequence. */
  public A298171() {
    super(1, 1, 1, 3, new int[] {2, 4, 5},
      (n, b) -> b.apply(n).add(Z.valueOf(2).multiply(n)));
  }
}
