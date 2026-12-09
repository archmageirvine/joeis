package irvine.oeis.a264;

import irvine.oeis.LambdaSequence;

/**
 * A264384 Number of (6+1)X(n+1) arrays of permutations of 0..n*7+6 with each element having directed index change 2,-2 -1,0 -1,2 1,0 or 0,-1.
 * @author Gregory Morse
 */
public class A264384 extends LambdaSequence {

  /** Construct the sequence. */
  public A264384() {
    super(1, n -> new A264379().matrixElement(6, Math.toIntExact(n)));
  }
}
