package irvine.oeis.a379;

import irvine.oeis.transform.ComplementaryDivisorPairs;

/**
 * A379753 Numbers that set records in A379752.
 * @author Gregory Morse
 */
public class A379753 extends ComplementaryDivisorPairs {

  /** Construct the sequence. */
  public A379753() {
    super(Kind.INCOMPARABLE_SUPPORTS, Record.INDEX);
  }
}
