package irvine.oeis.a135;

import irvine.math.function.Functions;
import irvine.math.z.Z;
import irvine.oeis.recur.ConstantOrderRecurrence;

/**
 * A135507 a(1) = 1; for n &gt; 1, a(n) = 2*a(n-1) + lcm(a(n-1),n).
 * @author Gregory Morse
 */
public class A135507 extends ConstantOrderRecurrence {

  /** Construct the sequence. */
  public A135507() {
    super(1, 1, 0, "1");
  }

  @Override
  protected Z compute(final int n) {
    return a(n - 1).multiply(2).add(Functions.LCM.z(a(n - 1), Z.valueOf(n)));
  }
}
