package irvine.oeis.a391;

import irvine.oeis.CompositionFirstSums;
import irvine.oeis.CompositionPartArray;

/**
 * A391984 Irregular triangle read by rows where row n lists the trimmed zero-based partial alternating sums of the reversed n-th composition in standard order.
 * @author Gregory Morse
 */
public class A391984 extends CompositionPartArray {

  /** Construct the sequence. */
  public A391984() {
    super(1, p -> CompositionFirstSums.alternating(p, false, true));
  }
}
