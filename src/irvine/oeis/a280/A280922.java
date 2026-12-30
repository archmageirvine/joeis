package irvine.oeis.a280;

import irvine.oeis.LambdaSequence;

/**
 * A280922 Degree of Sp(n,C), the symplectic group, as an algebraic variety.
 * @author Gregory Morse
 */
public class A280922 extends LambdaSequence {

  /** Construct the sequence. */
  public A280922() {
    super(1, n -> A280921.minor(2 * n + 1));
  }
}
