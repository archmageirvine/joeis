package irvine.oeis.a389;

import irvine.oeis.RestrictedRunRanks;

/**
 * A389516 Standard composition numbers of compositions whose maximal runs R all satisfy length(R) &lt; first(R).
 * @author Gregory Morse
 */
public class A389516 extends RestrictedRunRanks {

  /** Construct the sequence. */
  public A389516() {
    super(1, (len, part) -> len.intValue() < part.intValue());
  }
}
