package irvine.oeis.a325;

import irvine.oeis.LambdaSequence;

/**
 * A325206 a(n) is the number of labeled rooted trees on a set of size n where each node has at most 7 neighbors that are further away from the root than the node itself.
 * @author Gregory Morse
 */
public class A325206 extends LambdaSequence {

  /** Construct the sequence. */
  public A325206() {
    super(0, n -> A325201.count(Math.toIntExact(n), 7));
  }
}
