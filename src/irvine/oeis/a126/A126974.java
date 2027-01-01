package irvine.oeis.a126;

import irvine.math.function.Functions;
import irvine.math.z.Z;
import irvine.oeis.CachedSequence;

/**
 * A126974 a(1)=0. a(2)=1. a(n) = a(d(n)) + a(phi(n)), where d(n) = A000005(n), phi(n) = A000010(n).
 * @author Gregory Morse
 */
public class A126974 extends CachedSequence {

  /** Construct the sequence. */
  public A126974() {
    super(1, (self, n) -> n.compareTo(Z.TWO) <= 0 ? n.subtract(1) : self.a(Functions.SIGMA0.z(n)).add(self.a(Functions.PHI.z(n))));
  }
}
