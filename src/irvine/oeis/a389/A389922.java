package irvine.oeis.a389;

import irvine.math.function.Functions;
import irvine.oeis.CompositionRankFilter;

/**
 * A389922 Standard composition numbers of integer compositions with minimum = length.
 * @author Gregory Morse
 */
public class A389922 extends CompositionRankFilter {

  /** Construct the sequence. */
  public A389922() {
    super(1, p -> p.length != 0 && Functions.MIN.i(p) == p.length);
  }
}
