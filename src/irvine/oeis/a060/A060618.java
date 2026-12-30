package irvine.oeis.a060;

import irvine.oeis.LambdaSequence;

/**
 * A060618 Number of flips between the d-dimensional tilings of the unary zonotope Z(D,d). Here d=8 and D varies.
 * @author Gregory Morse
 */
public class A060618 extends LambdaSequence {

  /** Construct the sequence. */
  public A060618() {
    super(8, n -> A060638.flips(n.intValue(), 8));
  }
}
