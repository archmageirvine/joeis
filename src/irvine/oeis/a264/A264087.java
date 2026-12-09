package irvine.oeis.a264;

import irvine.oeis.LambdaSequence;

/**
 * A264087 Number of (n+1)X(5+1) arrays of permutations of 0..n*6+5 with each element having index change +-(.,.) 0,0 0,1 or 2,-2.
 * @author Gregory Morse
 */
public class A264087 extends LambdaSequence {

  /** Construct the sequence. */
  public A264087() {
    super(1, n -> new A264090().matrixElement(Math.toIntExact(n), 5));
  }
}
