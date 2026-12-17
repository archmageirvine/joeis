package irvine.oeis.a324;

import irvine.oeis.PartialSumSequence;

/**
 * A324692 a(n) = partial sums of A324672.
 * @author Gregory Morse
 */
public class A324692 extends PartialSumSequence {

  /** Construct the sequence. */
  public A324692() {
    super(0, new A324672().prepend(0));
  }
}
