package irvine.oeis.a220;

import irvine.oeis.LambdaSequence;

/**
 * A220601 Number of ways to reciprocally link elements of an nX7 array either to themselves or to exactly two horizontal, vertical and antidiagonal neighbors, without 3-loops.
 * @author Gregory Morse
 */
public class A220601 extends LambdaSequence {

  /** Construct the sequence. */
  public A220601() {
    super(1, new A220602().strip(7, false));
  }
}
