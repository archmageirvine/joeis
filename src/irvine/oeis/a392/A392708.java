package irvine.oeis.a392;

import irvine.oeis.CompositionFirstSums;
import irvine.oeis.CompositionRankFilter;

/**
 * A392708
 * @author Gregory Morse
 */
public class A392708 extends CompositionRankFilter {

  /** Construct the sequence. */
  public A392708() {
    super(1, p -> CompositionFirstSums.distinctSums(p, true));
  }
}
