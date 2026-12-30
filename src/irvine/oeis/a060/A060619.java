package irvine.oeis.a060;

import irvine.oeis.LambdaSequence;

/**
 * A060619 Number of flips between the d-dimensional tilings of the unary zonotope Z(D,d). Here d=9 and D varies.
 * @author Gregory Morse
 */
public class A060619 extends LambdaSequence {

  /** Construct the sequence. */
  public A060619() {
    super(9, n -> A060638.flips(n.intValue(), 9));
  }
}
