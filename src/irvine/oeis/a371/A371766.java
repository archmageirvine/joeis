package irvine.oeis.a371;

import irvine.math.z.Z;
import irvine.oeis.Sequence0;

/**
 * A371766 Triangle read by rows: T(n, k) = A371898(n, k) / A371767(n, k).
 * @author Gregory Morse
 */
public class A371766 extends Sequence0 {

  private final A371898 mA = new A371898();
  private final A371767 mB = new A371767();

  @Override
  public Z next() {
    return mA.next().divide(mB.next());
  }
}
