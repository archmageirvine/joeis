package irvine.oeis.a103;

import irvine.oeis.LambdaSequence;

/**
 * A103285 Main diagonal of triangle A103284, in which row n+1 is formed by sorting, in ascending order, the result of the convolution of row n with {1,1}.
 * @author Gregory Morse
 */
public class A103285 extends LambdaSequence {
  /** Construct the sequence. */
  public A103285() {
    this(new A103284());
  }

  private A103285(final A103284 triangle) {
    super(0, n -> triangle.triangleElement(Math.toIntExact(n), Math.toIntExact(n)));
  }
}
