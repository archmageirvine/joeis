package irvine.oeis.a379;

import irvine.oeis.transform.ComplementaryDivisorPairs;

/**
 * A379773 Numbers that set records in A379772.
 * @author Gregory Morse
 */
public class A379773 extends ComplementaryDivisorPairs {

  /** Construct the sequence. */
  public A379773() {
    super(Kind.NESTED_SUPPORTS, Record.INDEX);
  }
}
