package irvine.oeis.a127;

import irvine.oeis.LambdaSequence;
import irvine.oeis.a321.A321963;

/**
 * A127059 Column 2 of triangle A127058.
 * @author Gregory Morse
 */
public class A127059 extends LambdaSequence {

  /** Construct the sequence. */
  public A127059() {
    this(new A321963());
  }

  private A127059(final A321963 source) {
    super(0, n -> source.a(n.longValue()).multiply(3));
  }
}
