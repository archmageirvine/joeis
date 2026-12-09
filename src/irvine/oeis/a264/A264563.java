package irvine.oeis.a264;

import irvine.oeis.LambdaSequence;

/**
 * A264563 Number of (n+1)X(n+1) arrays of permutations of 0..(n+1)^2-1 with each element having directed index change 1,0 1,1 0,-1 or -1,1.
 * @author Gregory Morse
 */
public class A264563 extends LambdaSequence {

  /** Construct the sequence. */
  public A264563() {
    super(1, n -> new A264569().matrixElement(Math.toIntExact(n), Math.toIntExact(n)));
  }
}
