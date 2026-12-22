package irvine.oeis.a179;

import irvine.math.z.Z;
import irvine.oeis.recur.ConstantOrderRecurrence;

/**
 * A179956 a(n) is the smallest integer that contains a(n-1) but does not begin with a(n-1).
 * @author Gregory Morse
 */
public class A179956 extends ConstantOrderRecurrence {

  /** Construct the sequence. */
  public A179956() {
    super(1, 1, 0, "1, 21");
  }

  @Override
  protected Z compute(final int n) {
    return Z.valueOf(10).pow(Z.valueOf(n).subtract(1)).add(a(n - 1));
  }
}
