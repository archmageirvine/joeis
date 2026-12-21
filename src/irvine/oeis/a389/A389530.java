package irvine.oeis.a389;

import irvine.oeis.RestrictedRunRanks;

/**
 * A389530 Standard composition numbers of compositions whose maximal runs all belong to {(1), (2,2), (3,3,3), ...}.
 * @author Gregory Morse
 */
public class A389530 extends RestrictedRunRanks {

  /** Construct the sequence. */
  public A389530() {
    super(1, (len, part) -> len.intValue() == part.intValue());
  }
}
