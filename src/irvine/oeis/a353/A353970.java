package irvine.oeis.a353;

import irvine.oeis.gf.SubsetSumRepresentationSequence;

/**
 * A353970 a(n) is the number of ways to write n as a sum of distinct terms of A353969.
 * @author Gregory Morse
 */
public class A353970 extends SubsetSumRepresentationSequence {

  /** Construct the sequence. */
  public A353970() {
    super(0, new A353969());
  }
}
