package irvine.oeis.a244;

import irvine.oeis.partition.SmallestRowTableaux;

/**
 * A244101 Number of ballot sequences of length n having 4 largest parts.
 * @author Gregory Morse
 */
public class A244101 extends SmallestRowTableaux {
  /** Construct the sequence. */
  public A244101() {
    super(4, 4);
  }
}
