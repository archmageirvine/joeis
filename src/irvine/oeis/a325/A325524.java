package irvine.oeis.a325;

import irvine.oeis.DifferenceSequence;

/**
 * A325524 Difference sequence of A325431.
 * @author Gregory Morse
 */
public class A325524 extends DifferenceSequence {

  /** Construct the sequence. */
  public A325524() {
    super(1, new A325431());
  }
}
