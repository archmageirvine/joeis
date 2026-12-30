package irvine.oeis.a326;

import irvine.oeis.transform.BinomialTransformSequence;

/**
 * A326967 Number of sets of subsets of {1..n} where every covered vertex is the unique common element of some subset of the edges.
 * @author Gregory Morse
 */
public class A326967 extends BinomialTransformSequence {

  /** Construct the sequence. */
  public A326967() {
    super(0, new A326960(), 0);
  }
}
