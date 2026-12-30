package irvine.oeis.a060;

import irvine.oeis.LambdaSequence;

/**
 * A060622 Number of flips between the d-dimensional tilings of the unary zonotope Z(D,d). Here the codimension D-d is equal to 4 and d varies.
 * @author Gregory Morse
 */
public class A060622 extends LambdaSequence {

  /** Construct the sequence. */
  public A060622() {
    super(0, n -> A060638.flips(n.intValue() + 4, n.intValue()));
  }
}
