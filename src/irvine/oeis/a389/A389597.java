package irvine.oeis.a389;

import irvine.oeis.CompositionParts;
import irvine.oeis.CompositionRankFilter;

/**
 * A389597 Standard composition numbers of integer compositions with all distinct first differences.
 * @author Gregory Morse
 */
public class A389597 extends CompositionRankFilter {

  /** Construct the sequence. */
  public A389597() {
    super(1, p -> CompositionParts.allDistinct(CompositionParts.differences(p, false)));
  }
}
