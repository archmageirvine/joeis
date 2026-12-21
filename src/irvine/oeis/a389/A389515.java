package irvine.oeis.a389;

import irvine.oeis.RestrictedRunRanks;

/**
 * A389515 Standard composition numbers of compositions whose maximal runs R all satisfy length(R) &gt; first(R).
 * @author Gregory Morse
 */
public class A389515 extends RestrictedRunRanks {

  /** Construct the sequence. */
  public A389515() {
    super(1, (len, part) -> len.intValue() > part.intValue());
  }
}
