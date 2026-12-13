package irvine.oeis.a289;

import irvine.math.z.Z;
import irvine.oeis.Sequence1;
import irvine.oeis.a101.A101296;

/**
 * A289628 Compound filter (for the structure of the multiplicative group of integers modulo n &amp; prime signature of n): a(n) = P(A289626(n), A101296(n)), where P(n,k) is sequence A000027 used as a pairing function.
 * @author Gregory Morse
 */
public class A289628 extends Sequence1 {

  private final A289626 mUnitGroup = new A289626();
  private final A101296 mSignature = new A101296();

  @Override
  public Z next() {
    final Z s = mUnitGroup.next();
    final Z t = mSignature.next();
    return s.add(t).square().add(2).subtract(s).subtract(t.multiply(3)).divide2();
  }
}
