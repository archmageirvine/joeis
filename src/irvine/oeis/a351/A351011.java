package irvine.oeis.a351;

import irvine.oeis.CompositionStatisticFilter;

/**
 * A351011 Numbers k such that the k-th composition in standard order has even length and alternately equal and unequal parts, i.e., all run-lengths equal to 2.
 * @author Gregory Morse
 */
public class A351011 extends CompositionStatisticFilter {

  /** Construct the sequence. */
  public A351011() {
    super(1, p -> twins(p, false, true));
  }
}
