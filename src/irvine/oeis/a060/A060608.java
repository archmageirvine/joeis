package irvine.oeis.a060;

import irvine.oeis.LambdaSequence;

/**
 * A060608 Number of flips between the d-dimensional tilings of the unary zonotope Z(D,d). Here d=3 and D varies.
 * @author Gregory Morse
 */
public class A060608 extends LambdaSequence {

  /** Construct the sequence. */
  public A060608() {
    super(3, n -> A060638.flips(n.intValue(), 3));
  }
}
