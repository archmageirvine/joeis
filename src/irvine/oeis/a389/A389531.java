package irvine.oeis.a389;

import irvine.oeis.RestrictedRunRanks;

/**
 * A389531 Standard composition numbers of compositions whose maximal runs R all satisfy length(R) != first(R).
 * @author Gregory Morse
 */
public class A389531 extends RestrictedRunRanks {

  /** Construct the sequence. */
  public A389531() {
    super(1, (len, part) -> len.intValue() != part.intValue());
  }
}
