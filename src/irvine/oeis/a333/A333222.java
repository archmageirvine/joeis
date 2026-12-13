package irvine.oeis.a333;

import irvine.oeis.CompositionParts;
import irvine.oeis.CompositionRankFilter;

/**
 * A333222
 * @author Gregory Morse
 */
public class A333222 extends CompositionRankFilter {

  /** Construct the sequence. */
  public A333222() {
    super(1, p -> CompositionParts.uniqueIntervals(p, false));
  }
}
