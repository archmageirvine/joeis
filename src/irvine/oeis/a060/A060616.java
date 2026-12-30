package irvine.oeis.a060;

import irvine.oeis.LambdaSequence;

/**
 * A060616 Number of flips between the d-dimensional tilings of the unary zonotope Z(D,d). Here d=6 and D varies.
 * @author Gregory Morse
 */
public class A060616 extends LambdaSequence {

  /** Construct the sequence. */
  public A060616() {
    super(6, n -> A060638.flips(n.intValue(), 6));
  }
}
