package irvine.oeis.a349;

import irvine.oeis.CompositionStatisticFilter;

/**
 * A349057 Numbers k such that the k-th composition in standard order is not weakly alternating.
 * @author Gregory Morse
 */
public class A349057 extends CompositionStatisticFilter {

  /** Construct the sequence. */
  public A349057() {
    super(1, p -> !isAlternating(p, false));
  }
}
