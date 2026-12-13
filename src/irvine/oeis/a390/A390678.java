package irvine.oeis.a390;

import java.util.Arrays;

import irvine.oeis.CompositionFirstSums;
import irvine.oeis.CompositionRankFilter;

/**
 * A390678 Numbers k such that (1) the k-th composition in standard order contains no 1's, and (2) there is no composition whose first sums are the k-th composition in standard order.
 * @author Gregory Morse
 */
public class A390678 extends CompositionRankFilter {

  /** Construct the sequence. */
  public A390678() {
    super(1, p -> p.length > 0 && Arrays.stream(p).noneMatch(v -> v == 1) && CompositionFirstSums.preimages(p, 1) == 0);
  }
}
