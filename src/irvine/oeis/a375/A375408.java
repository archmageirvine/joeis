package irvine.oeis.a375;

import irvine.oeis.CompositionStatisticFilter;

/**
 * A375408 Numbers k such that the k-th composition in standard order is not weakly increasing or weakly decreasing.
 * @author Gregory Morse
 */
public class A375408 extends CompositionStatisticFilter {

  /** Construct the sequence. */
  public A375408() {
    super(1, p -> !ordered(p, 1, true) && !ordered(p, 1, false));
  }
}
