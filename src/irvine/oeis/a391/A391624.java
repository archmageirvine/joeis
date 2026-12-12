package irvine.oeis.a391;

import irvine.oeis.CompositionFirstSums;
import irvine.oeis.CompositionRankFilter;

/**
 * A391624
 * @author Gregory Morse
 */
public class A391624 extends CompositionRankFilter {

  /** Construct the sequence. */
  public A391624() {
    super(1, p -> p.length > 0 && CompositionFirstSums.preimages(p, 0) <= 1);
  }
}
