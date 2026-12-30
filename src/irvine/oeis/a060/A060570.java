package irvine.oeis.a060;

import irvine.oeis.LambdaSequence;

/**
 * A060570 Number of flips between the d-dimensional tilings of the unary zonotope Z(D,d). Here d=2 and D varies.
 * @author Gregory Morse
 */
public class A060570 extends LambdaSequence {

  /** Construct the sequence. */
  public A060570() {
    super(2, n -> A060638.flips(n.intValue(), 2));
  }
}
