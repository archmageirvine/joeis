package irvine.oeis.a111;

import irvine.oeis.PartialSumSequence;

/**
 * A111522 Sequence is {a(4,n)}, where a(m,n) is defined at sequence A111518.
 * @author Gregory Morse
 */
public class A111522 extends PartialSumSequence {

  /** Construct the sequence. */
  public A111522() {
    super(0, new A111521());
  }
}
