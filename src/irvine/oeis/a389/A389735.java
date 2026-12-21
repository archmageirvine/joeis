package irvine.oeis.a389;

import irvine.oeis.CompositionParts;
import irvine.oeis.CompositionRankFilter;

/**
 * A389735 Standard composition numbers of integer compositions that do not comprise a finite arithmetic progression.
 * @author Gregory Morse
 */
public class A389735 extends CompositionRankFilter {

  /** Construct the sequence. */
  public A389735() {
    super(1, p -> !CompositionParts.allEqual(CompositionParts.differences(p, false)));
  }
}
