package irvine.oeis.a244;

import irvine.oeis.partition.SmallestRowTableaux;

/**
 * A244103 Number of ballot sequences of length n having 6 largest parts.
 * @author Gregory Morse
 */
public class A244103 extends SmallestRowTableaux {
  /** Construct the sequence. */
  public A244103() {
    super(6, 6);
  }
}
