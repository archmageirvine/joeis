package irvine.oeis.a244;

import irvine.oeis.partition.SmallestRowTableaux;

/**
 * A244102 Number of ballot sequences of length n having 5 largest parts.
 * @author Gregory Morse
 */
public class A244102 extends SmallestRowTableaux {
  /** Construct the sequence. */
  public A244102() {
    super(5, 5);
  }
}
