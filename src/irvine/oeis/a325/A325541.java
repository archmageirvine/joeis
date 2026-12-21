package irvine.oeis.a325;

import irvine.oeis.DifferenceSequence;

/**
 * A325541 Difference sequence of A325539.
 * @author Gregory Morse
 */
public class A325541 extends DifferenceSequence {

  /** Construct the sequence. */
  public A325541() {
    super(1, new A325539());
  }
}
