package irvine.oeis.a389;

import irvine.oeis.CompositionRankFilter;

/**
 * A389923 Standard composition numbers of integer compositions with last part = length.
 * @author Gregory Morse
 */
public class A389923 extends CompositionRankFilter {

  /** Construct the sequence. */
  public A389923() {
    super(1, p -> p.length != 0 && p[p.length - 1] == p.length);
  }
}
