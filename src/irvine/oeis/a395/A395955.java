package irvine.oeis.a395;

import irvine.oeis.RationalLambdaSequence;

/**
 * A395955 Numerator of the n-th moment of the probability distribution of distances from the center of a unit disk to a line passing through two points independently and uniformly selected at random in the disk.
 * @author Gregory Morse
 */
public class A395955 extends RationalLambdaSequence {

  /** Construct the sequence. */
  public A395955() {
    super(0, n -> A395207.ratio(n + 1).multiply(8).divide(n + 2).divide(n + 4));
  }
}
