package irvine.oeis.a354;

import irvine.oeis.gf.SubsetSumRepresentationSequence;

/**
 * A354006 a(n) is the number of ways to write n as a sum of distinct terms of A354005.
 * @author Gregory Morse
 */
public class A354006 extends SubsetSumRepresentationSequence {

  /** Construct the sequence. */
  public A354006() {
    super(0, new A354005());
  }
}
