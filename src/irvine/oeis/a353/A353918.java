package irvine.oeis.a353;

import irvine.oeis.gf.SubsetSumRepresentationSequence;

/**
 * A353918 a(n) is the number of ways to write n as a sum of distinct terms of A353889.
 * @author Gregory Morse
 */
public class A353918 extends SubsetSumRepresentationSequence {

  /** Construct the sequence. */
  public A353918() {
    super(0, new A353889());
  }
}
