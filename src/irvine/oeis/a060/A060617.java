package irvine.oeis.a060;

import irvine.oeis.LambdaSequence;

/**
 * A060617 Number of flips between the d-dimensional tilings of the unary zonotope Z(D,d). Here d=7 and D varies.
 * @author Gregory Morse
 */
public class A060617 extends LambdaSequence {

  /** Construct the sequence. */
  public A060617() {
    super(7, n -> A060638.flips(n.intValue(), 7));
  }
}
