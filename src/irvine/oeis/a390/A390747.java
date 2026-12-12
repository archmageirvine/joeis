package irvine.oeis.a390;

import irvine.oeis.CompositionFirstSums;
import irvine.oeis.CompositionRankFilter;

/**
 * A390747
 * @author Gregory Morse
 */
public class A390747 extends CompositionRankFilter {

  /** Construct the sequence. */
  public A390747() {
    super(1, p -> p.length > 0 && CompositionFirstSums.preimages(p, 0) == 0);
  }
}
