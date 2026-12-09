package irvine.oeis.a263;

import irvine.oeis.LambdaSequence;

/**
 * A263420 Number of n X 2 arrays of permutations of 0..n*2-1 with each element moved a city block distance of 0 or 2.
 * @author Gregory Morse
 */
public class A263420 extends LambdaSequence {

  /** Construct the sequence. */
  public A263420() {
    super(1, n -> new A263424().matrixElement(Math.toIntExact(n), 2));
  }
}
