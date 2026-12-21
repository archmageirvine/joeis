package irvine.oeis.a389;

import irvine.oeis.RestrictedRunRanks;

/**
 * A389513 Standard composition numbers of compositions whose maximal runs R all satisfy length(R) &gt;= first(R).
 * @author Gregory Morse
 */
public class A389513 extends RestrictedRunRanks {

  /** Construct the sequence. */
  public A389513() {
    super(1, (len, part) -> len.intValue() >= part.intValue());
  }
}
