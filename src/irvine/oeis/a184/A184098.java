package irvine.oeis.a184;

import irvine.oeis.LambdaSequence;

/**
 * A184098 Number of n X n toroidal 0..2 arrays with each element having the sum of its vertical neighbors equal to the sum of its horizontal neighbors.
 * @author Gregory Morse
 */
public class A184098 extends LambdaSequence {

  /** Construct the sequence. */
  public A184098() {
    super(1, n -> A184097.count(3, n));
  }
}
