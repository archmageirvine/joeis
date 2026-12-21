package irvine.oeis.a389;

import irvine.oeis.CompositionParts;
import irvine.oeis.CompositionRankFilter;

/**
 * A389738 Standard composition numbers of compositions without all distinct 0-prepended first differences.
 * @author Gregory Morse
 */
public class A389738 extends CompositionRankFilter {

  /** Construct the sequence. */
  public A389738() {
    super(1, p -> !CompositionParts.allDistinct(CompositionParts.differences(p, true)));
  }
}
