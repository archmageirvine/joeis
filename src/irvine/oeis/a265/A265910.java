package irvine.oeis.a265;

import irvine.math.z.Z;
import irvine.oeis.LambdaSequence;
import irvine.oeis.a263.A263273;

/**
 * A265910 Zero-based column index to array A265345.
 * @author Gregory Morse
 */
public class A265910 extends LambdaSequence {

  private static final A263273 REVERSE = new A263273();

  /** Construct the sequence. */
  public A265910() {
    super(1, n -> column(REVERSE.a(n)));
  }

  static Z reverse(final long n) {
    return REVERSE.a(n);
  }

  static Z column(final Z x) {
    return REVERSE.a(x.shiftRight(x.getLowestSetBit() + 1));
  }
}
