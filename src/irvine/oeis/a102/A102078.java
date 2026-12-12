package irvine.oeis.a102;

import irvine.oeis.LambdaSequence;
import irvine.oeis.a014.A014784;

/**
 * A102078 Second column of triangle A014784.
 * @author Gregory Morse
 */
public class A102078 extends LambdaSequence {

  /** Construct the sequence. */
  public A102078() {
    this(new A014784());
  }

  private A102078(final A014784 triangle) {
    super(1, n -> triangle.get(n.intValue() + 1, 2));
  }
}
