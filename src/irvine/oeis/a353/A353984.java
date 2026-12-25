package irvine.oeis.a353;

import irvine.oeis.gf.SubsetSumRepresentationSequence;

/**
 * A353984 a(n) is the number of ways to write n as a sum of distinct terms of A353983.
 * @author Gregory Morse
 */
public class A353984 extends SubsetSumRepresentationSequence {

  /** Construct the sequence. */
  public A353984() {
    super(0, new A353983());
  }
}
