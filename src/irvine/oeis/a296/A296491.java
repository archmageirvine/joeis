package irvine.oeis.a296;

import irvine.math.z.Z;
import irvine.oeis.cons.ComplementaryRatioSumSequence;

/**
 * A296491 Decimal expansion of ratio-sum for A294170; see Comments.
 * @author Gregory Morse
 */
public class A296491 extends ComplementaryRatioSumSequence {

  /** Construct the sequence. */
  public A296491() {
    super(1, 1, 1, 2, new int[] {3, 4, 5},
      (n, b) -> b.apply(n).add(Z.valueOf(2).multiply(n)));
  }
}
