package irvine.oeis.a264;

import irvine.oeis.LambdaSequence;

/**
 * A264564 Number of (n+1)X(3+1) arrays of permutations of 0..n*4+3 with each element having directed index change 1,0 1,1 0,-1 or -1,1.
 * @author Gregory Morse
 */
public class A264564 extends LambdaSequence {

  /** Construct the sequence. */
  public A264564() {
    super(1, n -> new A264569().matrixElement(Math.toIntExact(n), 3));
  }
}
