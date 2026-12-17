package irvine.oeis.a220;

import irvine.oeis.LambdaSequence;

/**
 * A220680 Number of ways to reciprocally link elements of an nX7 array either to themselves or to exactly two horizontal, vertical and antidiagonal neighbors, without consecutive collinear links.
 * @author Gregory Morse
 */
public class A220680 extends LambdaSequence {

  /** Construct the sequence. */
  public A220680() {
    super(1, new A220681().strip(7, false));
  }
}
