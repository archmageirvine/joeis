package irvine.oeis.a391;

import irvine.oeis.CompositionFirstSums;
import irvine.oeis.CompositionPartArray;

/**
 * A391983 Irregular triangle read by rows where row n lists the trimmed zero-based partial alternating sums of the n-th composition in standard order.
 * @author Gregory Morse
 */
public class A391983 extends CompositionPartArray {

  /** Construct the sequence. */
  public A391983() {
    super(1, p -> CompositionFirstSums.alternating(p, false, false));
  }
}
