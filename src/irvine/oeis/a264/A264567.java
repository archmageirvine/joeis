package irvine.oeis.a264;

import irvine.oeis.LambdaSequence;

/**
 * A264567 Number of (n+1)X(6+1) arrays of permutations of 0..n*7+6 with each element having directed index change 1,0 1,1 0,-1 or -1,1.
 * @author Gregory Morse
 */
public class A264567 extends LambdaSequence {

  /** Construct the sequence. */
  public A264567() {
    super(1, n -> new A264569().matrixElement(Math.toIntExact(n), 6));
  }
}
