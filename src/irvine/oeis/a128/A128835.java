package irvine.oeis.a128;

import irvine.math.z.Z;
import irvine.oeis.recur.ConstantOrderRecurrence;

/**
 * A128835 Numbers n such that n^n == 2 (mod 7), or 7 divides n^n-2.
 * @author Gregory Morse
 */
public class A128835 extends ConstantOrderRecurrence {

  /** Construct the sequence. */
  public A128835() {
    super(1, 6, 0, "11, 16, 32, 37, 38, 40");
  }

  @Override
  protected Z compute(final int n) {
    return a(n - 6).add(42);
  }
}
