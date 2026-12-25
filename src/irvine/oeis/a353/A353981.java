package irvine.oeis.a353;

import irvine.oeis.gf.SubsetSumRepresentationSequence;

/**
 * A353981 a(n) is the number of ways to write n as a sum of distinct terms of A353980.
 * @author Gregory Morse
 */
public class A353981 extends SubsetSumRepresentationSequence {

  /** Construct the sequence. */
  public A353981() {
    super(0, new A353980());
  }
}
