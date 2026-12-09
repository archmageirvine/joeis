package irvine.oeis.a349;

import irvine.oeis.CompositionStatisticFilter;

/**
 * A349799 Numbers k such that the k-th composition in standard order is weakly alternating but has at least two adjacent equal parts.
 * @author Gregory Morse
 */
public class A349799 extends CompositionStatisticFilter {

  /** Construct the sequence. */
  public A349799() {
    super(1, p -> isAlternating(p, false) && !isAntiRun(p));
  }
}
