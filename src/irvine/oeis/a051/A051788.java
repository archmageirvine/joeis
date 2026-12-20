package irvine.oeis.a051;

import irvine.math.z.Z;
import irvine.oeis.a005.A005282;

/**
 * A051788 a(1) = 1, a(2) = 3; for n&gt;2, a(n) = least value &gt; a(n-1) such that pairwise differences are unique.
 * @author Sean A. Irvine
 */
public class A051788 extends A005282 {

  /** Construct the sequence. */
  public A051788() {
    super(Z.ONE, Z.THREE);
  }
}
