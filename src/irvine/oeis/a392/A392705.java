package irvine.oeis.a392;

import irvine.math.z.Z;
import irvine.oeis.CompositionFirstSums;
import irvine.oeis.CompositionPartSequence;

/**
 * A392705 Negated least odd-indexed part in row n of A391983 (the 0-based partial alternating sums of the n-th composition in standard order).
 * @author Gregory Morse
 */
public class A392705 extends CompositionPartSequence {

  /** Construct the sequence. */
  public A392705() {
    super(1, 1, p -> Z.valueOf(-Math.min(0, CompositionFirstSums.leastByParity(p, 1))));
  }
}
