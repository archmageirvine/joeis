package irvine.oeis.a389;

import irvine.math.function.Functions;
import irvine.oeis.CompositionRankFilter;

/**
 * A389532 Standard composition numbers of integer compositions with maximum = length.
 * @author Gregory Morse
 */
public class A389532 extends CompositionRankFilter {

  /** Construct the sequence. */
  public A389532() {
    super(1, p -> p.length != 0 && Functions.MAX.i(p) == p.length);
  }
}
