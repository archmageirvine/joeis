package irvine.oeis.a174;

import irvine.math.z.Z;
import irvine.oeis.a154.A154647;

/**
 * A174678 Sequence A154647 adjusted to leading ones:t(n,m)=A154647(n,m)-A154647(n,0)+1.
 * @author Gregory Morse
 */
public class A174678 extends A154647 {

  @Override
  protected Z compute(final int n, final int k) {
    return super.compute(n, k).subtract(super.compute(n, 0)).add(1);
  }
}
