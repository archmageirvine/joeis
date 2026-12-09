package irvine.oeis.a356;

import irvine.oeis.CompositionStatisticFilter;

/**
 * A356841 Numbers k such that the k-th composition in standard order covers an interval of positive integers (gapless).
 * @author Gregory Morse
 */
public class A356841 extends CompositionStatisticFilter {

  /** Construct the sequence. */
  public A356841() {
    super(1, p -> coversInterval(p, false));
  }
}
