package irvine.oeis.a111;

import irvine.oeis.PartialSumSequence;

/**
 * A111520 Sequence is {a(2,n)}, where a(m,n) is defined at sequence A111518.
 * @author Gregory Morse
 */
public class A111520 extends PartialSumSequence {

  /** Construct the sequence. */
  public A111520() {
    super(0, new A111519());
  }
}
