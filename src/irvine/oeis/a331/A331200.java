package irvine.oeis.a331;

import irvine.oeis.FactorizationImageSequence;

/**
 * A331200 Least number with each record number of factorizations into distinct factors &gt; 1.
 * @author Gregory Morse
 */
public class A331200 extends FactorizationImageSequence {

  /** Construct the sequence. */
  public A331200() {
    super(true, Mode.RECORD);
  }
}
