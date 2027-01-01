package irvine.oeis.a380;

import irvine.oeis.transform.ComplementaryDivisorPairs;

/**
 * A380033 Numbers that set records in A380032.
 * @author Gregory Morse
 */
public class A380033 extends ComplementaryDivisorPairs {

  /** Construct the sequence. */
  public A380033() {
    super(Kind.STRICT_SUPPORT, Record.INDEX);
  }
}
