package irvine.oeis.a264;

import irvine.oeis.LambdaSequence;

/**
 * A264358 Number of (n+1)X(n+1) arrays of permutations of 0..(n+1)^2-1 with each element having directed index change 0,0 0,2 1,0 or -1,-2.
 * @author Gregory Morse
 */
public class A264358 extends LambdaSequence {

  /** Construct the sequence. */
  public A264358() {
    super(1, n -> new A264364().matrixElement(Math.toIntExact(n), Math.toIntExact(n)));
  }
}
