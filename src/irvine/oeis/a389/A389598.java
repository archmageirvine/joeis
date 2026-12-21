package irvine.oeis.a389;

import irvine.oeis.CompositionParts;
import irvine.oeis.CompositionRankFilter;

/**
 * A389598 Standard composition numbers of compositions without distinct first differences.
 * @author Gregory Morse
 */
public class A389598 extends CompositionRankFilter {

  /** Construct the sequence. */
  public A389598() {
    super(1, p -> !CompositionParts.allDistinct(CompositionParts.differences(p, false)));
  }
}
