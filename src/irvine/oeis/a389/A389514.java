package irvine.oeis.a389;

import irvine.oeis.RestrictedRunRanks;

/**
 * A389514 Standard composition numbers of compositions whose maximal runs R all satisfy length(R) &lt;= first(R).
 * @author Gregory Morse
 */
public class A389514 extends RestrictedRunRanks {

  /** Construct the sequence. */
  public A389514() {
    super(1, (len, part) -> len.intValue() <= part.intValue());
  }
}
