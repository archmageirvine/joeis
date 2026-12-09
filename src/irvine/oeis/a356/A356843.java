package irvine.oeis.a356;

import java.util.Arrays;

import irvine.oeis.CompositionStatisticFilter;

/**
 * A356843 Numbers k such that the k-th composition in standard order covers an interval of positive integers (gapless) but contains no 1's.
 * @author Gregory Morse
 */
public class A356843 extends CompositionStatisticFilter {

  /** Construct the sequence. */
  public A356843() {
    super(1, p -> p.length > 0 && coversInterval(p, false) && Arrays.stream(p).noneMatch(v -> v == 1));
  }
}
