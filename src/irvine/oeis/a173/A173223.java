package irvine.oeis.a173;

import irvine.oeis.LambdaSequence;

/**
 * A173223 Column 2 of triangle A173220.
 * @author Gregory Morse
 */
public class A173223 extends LambdaSequence {

  /** Construct the sequence. */
  public A173223() {
    this(new A173220());
  }

  private A173223(final A173220 triangle) {
    super(0, n -> triangle.get(Math.toIntExact(n + 2), 2).multiply(n + 3).divide(n + 2));
  }
}
