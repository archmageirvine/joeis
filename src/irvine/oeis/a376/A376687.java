package irvine.oeis.a376;

import irvine.oeis.transform.ComplementaryDivisorPairs;

/**
 * A376687 Numbers that set records in A376281.
 * @author Gregory Morse
 */
public class A376687 extends ComplementaryDivisorPairs {

  /** Construct the sequence. */
  public A376687() {
    super(Kind.INCOMPARABLE, Record.INDEX);
  }
}
