package irvine.oeis.a182;

import irvine.math.z.Binomial;
import irvine.math.z.Z;
import irvine.oeis.a001.A001349;
import irvine.oeis.a331.A331123;

/**
 * A182223 Triangular array read by rows.  T(n,k) is the number of simple unlabeled graphs with n nodes having exactly k distinct components.
 * @author Gregory Morse
 */
public class A182223 extends A331123 {

  /** Construct the sequence. */
  public A182223() {
    super(0, new A001349());
  }

  @Override
  protected Z ways(final Z types, final int m, final int k) {
    return k == 1 ? Binomial.binomial(types.add(m - 1), m) : Z.ZERO;
  }
}
