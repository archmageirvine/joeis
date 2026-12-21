package irvine.oeis.a389;

import irvine.oeis.CompositionRankFilter;

/**
 * A389924 Standard composition numbers of integer compositions with first part = length.
 * @author Gregory Morse
 */
public class A389924 extends CompositionRankFilter {

  /** Construct the sequence. */
  public A389924() {
    super(1, p -> p.length != 0 && p[0] == p.length);
  }
}
