package irvine.oeis.a390;

import irvine.oeis.CompositionFirstSums;
import irvine.oeis.CompositionRankFilter;

/**
 * A390745
 * @author Gregory Morse
 */
public class A390745 extends CompositionRankFilter {

  /** Construct the sequence. */
  public A390745() {
    super(1, p -> p.length > 0 && CompositionFirstSums.preimages(p, 1) == 1);
  }
}
