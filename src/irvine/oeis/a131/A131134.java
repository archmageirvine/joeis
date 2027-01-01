package irvine.oeis.a131;

import irvine.math.z.Z;
import irvine.oeis.transform.MultiTransformSequence;

/**
 * A131134 a(1)=1. a(n) = (1/n + 1/a(n-1)) * lcm(n,a(n-1)).
 * @author Gregory Morse
 */
public class A131134 extends MultiTransformSequence {

  /** Construct the sequence. */
  public A131134() {
    super(1, (self, n) -> {
      final Z prev = self.a(n - 1);
      return prev.add(n).divide(prev.gcd(Z.valueOf(n)));
    }, "1");
  }
}
