package irvine.oeis.a389;

import irvine.oeis.CompositionParts;
import irvine.oeis.CompositionRankFilter;

/**
 * A389736 Standard composition numbers of integer compositions whose 0-prepended first differences are not all equal.
 * @author Gregory Morse
 */
public class A389736 extends CompositionRankFilter {

  /** Construct the sequence. */
  public A389736() {
    super(1, p -> !CompositionParts.allEqual(CompositionParts.differences(p, true)));
  }
}
