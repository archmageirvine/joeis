package irvine.oeis.a128;

import irvine.oeis.LambdaSequence;

/**
 * A128565 Column 1 of triangle A128564; a(n) equals the number of permutations of {1..n+2} with [n/2+1] inversions for n&gt;=0.
 * @author Gregory Morse
 */
public class A128565 extends LambdaSequence {

  private A128565(final A128564 triangle) {
    super(0, n -> triangle.a(n + 1, 1));
  }

  /** Construct the sequence. */
  public A128565() {
    this(new A128564());
  }
}
