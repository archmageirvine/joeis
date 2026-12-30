package irvine.oeis.a060;

import irvine.oeis.LambdaSequence;

/**
 * A060612 Number of flips between the d-dimensional tilings of the unary zonotope Z(D,d). Here d=4 and D varies.
 * @author Gregory Morse
 */
public class A060612 extends LambdaSequence {

  /** Construct the sequence. */
  public A060612() {
    super(4, n -> A060638.flips(Math.toIntExact(n), 4));
  }
}
