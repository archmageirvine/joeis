package irvine.oeis.a111;

import irvine.oeis.PartialSumSequence;

/**
 * A111523 Sequence is {a(5,n)}, where a(m,n) is defined at sequence A111518.
 * @author Gregory Morse
 */
public class A111523 extends PartialSumSequence {

  /** Construct the sequence. */
  public A111523() {
    super(0, new A111522());
  }
}
