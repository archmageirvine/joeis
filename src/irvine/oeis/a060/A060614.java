package irvine.oeis.a060;

import irvine.oeis.LambdaSequence;

/**
 * A060614 Number of flips between the d-dimensional tilings of the unary zonotope Z(D,d). Here d=5 and D varies.
 * @author Gregory Morse
 */
public class A060614 extends LambdaSequence {

  /** Construct the sequence. */
  public A060614() {
    super(5, n -> A060638.flips(n.intValue(), 5));
  }
}
