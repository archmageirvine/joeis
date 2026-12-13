package irvine.oeis.a389;

import irvine.oeis.CompositionPartArray;
import irvine.oeis.CompositionParts;

/**
 * A389733 Irregular triangle read by rows where row n is the 0-prepended first differences of the n-th composition in standard order.
 * @author Gregory Morse
 */
public class A389733 extends CompositionPartArray {

  /** Construct the sequence. */
  public A389733() {
    super(1, p -> CompositionParts.differences(p, true));
  }
}
