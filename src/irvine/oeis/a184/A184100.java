package irvine.oeis.a184;

import irvine.oeis.LambdaSequence;

/**
 * A184100 One quarter the number of n X n toroidal 0..3 arrays with each element having the sum of its vertical neighbors equal to the sum of its horizontal neighbors.
 * @author Gregory Morse
 */
public class A184100 extends LambdaSequence {

  /** Construct the sequence. */
  public A184100() {
    super(1, n -> A184097.count(4, n).divide(4));
  }
}
