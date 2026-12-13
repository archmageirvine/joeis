package irvine.oeis.a390;

import java.util.Arrays;

import irvine.oeis.CompositionFirstSums;
import irvine.oeis.CompositionRankFilter;

/**
 * A390678
 * @author Gregory Morse
 */
public class A390678 extends CompositionRankFilter {

  /** Construct the sequence. */
  public A390678() {
    super(1, p -> p.length > 0 && Arrays.stream(p).noneMatch(v -> v == 1) && CompositionFirstSums.preimages(p, 1) == 0);
  }
}
