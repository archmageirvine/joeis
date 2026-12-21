package irvine.oeis.a228;

import irvine.math.z.Z;
import irvine.oeis.recur.ConstantOrderRecurrence;

/**
 * A228341 Third diagonal (T(n,2)) of triangle in A228340.
 * @author Gregory Morse
 */
public class A228341 extends ConstantOrderRecurrence {

  /** Construct the sequence. */
  public A228341() {
    super(2, 2, 0, "1, 2");
  }

  @Override
  protected Z compute(final int n) {
    return a(n - 1).multiply(n).add(a(n - 2));
  }
}
