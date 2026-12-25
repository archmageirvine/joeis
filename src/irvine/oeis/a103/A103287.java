package irvine.oeis.a103;

import irvine.oeis.LambdaSequence;

/**
 * A103287 Main diagonal of triangle A103286, in which row n+1 is formed by sorting, in ascending order, the result of the convolution of row n with {2,1}.
 * @author Gregory Morse
 */
public class A103287 extends LambdaSequence {
  /** Construct the sequence. */
  public A103287() {
    this(new A103286());
  }

  private A103287(final A103286 triangle) {
    super(0, n -> triangle.triangleElement(Math.toIntExact(n), Math.toIntExact(n)));
  }
}
