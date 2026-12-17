package irvine.oeis.a220;

import irvine.oeis.LambdaSequence;

/**
 * A220600 Number of ways to reciprocally link elements of an nX6 array either to themselves or to exactly two horizontal, vertical and antidiagonal neighbors, without 3-loops.
 * @author Gregory Morse
 */
public class A220600 extends LambdaSequence {

  /** Construct the sequence. */
  public A220600() {
    super(1, new A220602().strip(6, false));
  }
}
