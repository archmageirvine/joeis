package irvine.oeis.a296;

import irvine.oeis.cons.ComplementaryPowerRatioSequence;

/**
 * A296848 Decimal expansion of limiting power-ratio for A295953; see Comments.
 * @author Gregory Morse
 */
public class A296848 extends ComplementaryPowerRatioSequence {

  /** Construct the sequence. */
  public A296848() {
    super(1, 1, 1, 3, new int[] {2, 4, 5},
      (n, b) -> b.apply(n).add(1));
  }
}
