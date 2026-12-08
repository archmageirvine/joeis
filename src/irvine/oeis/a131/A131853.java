package irvine.oeis.a131;

import irvine.oeis.FilterNumberSequence;

/**
 * A131853 Numbers m such that z(m)=(0,0) with z as defined in A131851.
 * @author Gregory Morse
 */
public class A131853 extends FilterNumberSequence {

  /** Construct the sequence. */
  public A131853() {
    super(1, 0, k -> A131851.realIs(k, 0) && A131851.imaginaryIs(k, 0));
  }
}
