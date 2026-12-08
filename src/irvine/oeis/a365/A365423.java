package irvine.oeis.a365;

import irvine.factor.util.FactorUtils;
import irvine.math.z.Z;
import irvine.oeis.FilterPositionSequence;
import irvine.oeis.a163.A163511;

/**
 * A365423 Odd numbers k for which k and A163511(k) have the same prime signature.
 * @author Gregory Morse
 */
public class A365423 extends FilterPositionSequence {

  /** Construct the sequence. */
  public A365423() {
    super(1, 0, new A163511(), (k, v) -> k > 0 && (k & 1) != 0 && FactorUtils.leastPrimeSignature(v).equals(FactorUtils.leastPrimeSignature(Z.valueOf(k))));
  }
}
