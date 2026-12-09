package irvine.oeis.a264;

import irvine.oeis.LambdaSequence;

/**
 * A264282 Number of (n+1)X(5+1) arrays of permutations of 0..n*6+5 with each element having directed index change 0,0 0,1 1,0 or -1,-2.
 * @author Gregory Morse
 */
public class A264282 extends LambdaSequence {

  /** Construct the sequence. */
  public A264282() {
    super(1, n -> new A264285().matrixElement(Math.toIntExact(n), 5));
  }
}
