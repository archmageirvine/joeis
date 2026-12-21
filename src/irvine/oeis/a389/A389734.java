package irvine.oeis.a389;

import irvine.oeis.CompositionParts;
import irvine.oeis.CompositionRankFilter;

/**
 * A389734 Standard composition numbers of compositions with all distinct 0-prepended first differences.
 * @author Gregory Morse
 */
public class A389734 extends CompositionRankFilter {

  /** Construct the sequence. */
  public A389734() {
    super(1, p -> CompositionParts.allDistinct(CompositionParts.differences(p, true)));
  }
}
