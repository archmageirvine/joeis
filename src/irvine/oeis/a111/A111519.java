package irvine.oeis.a111;

import irvine.oeis.PartialSumSequence;

/**
 * A111519 Sequence is {a(1,n)}, where a(m,n) is defined at sequence A111518.
 * @author Gregory Morse
 */
public class A111519 extends PartialSumSequence {

  /** Construct the sequence. */
  public A111519() {
    super(0, new A111518());
  }
}
