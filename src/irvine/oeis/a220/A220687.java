package irvine.oeis.a220;

import irvine.oeis.LambdaSequence;

/**
 * A220687 Number of ways to reciprocally link elements of an nX7 array either to themselves or to exactly two horizontal, vertical or antidiagonal neighbors.
 * @author Gregory Morse
 */
public class A220687 extends LambdaSequence {

  /** Construct the sequence. */
  public A220687() {
    super(1, new A220688().strip(7, false));
  }
}
