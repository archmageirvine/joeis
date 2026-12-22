package irvine.oeis.a325;

import irvine.oeis.LambdaSequence;

/**
 * A325208 a(n) is the number of labeled rooted trees on a set of size n where each node has at most 9 neighbors that are further away from the root than the node itself.
 * @author Gregory Morse
 */
public class A325208 extends LambdaSequence {

  /** Construct the sequence. */
  public A325208() {
    super(0, n -> A325201.count(Math.toIntExact(n), 9));
  }
}
