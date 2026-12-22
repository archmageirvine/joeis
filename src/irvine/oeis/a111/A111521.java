package irvine.oeis.a111;

import irvine.oeis.PartialSumSequence;

/**
 * A111521 Sequence is {a(3,n)}, where a(m,n) is defined at sequence A111518.
 * @author Gregory Morse
 */
public class A111521 extends PartialSumSequence {

  /** Construct the sequence. */
  public A111521() {
    super(0, new A111520());
  }
}
