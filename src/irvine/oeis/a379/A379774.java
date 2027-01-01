package irvine.oeis.a379;

import irvine.oeis.transform.ComplementaryDivisorPairs;

/**
 * A379774 Records in A379772.
 * @author Gregory Morse
 */
public class A379774 extends ComplementaryDivisorPairs {

  /** Construct the sequence. */
  public A379774() {
    super(Kind.NESTED_SUPPORTS, Record.VALUE);
  }
}
