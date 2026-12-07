package irvine.oeis.a361;

import java.util.HashSet;
import java.util.List;

import irvine.math.z.Z;
import irvine.oeis.AbstractSequence;

/**
 * A361924 Numbers whose infinitary divisors have distinct values of the infinitary totient function iphi (A091732).
 * @author Gregory Morse
 */
public class A361924 extends AbstractSequence {

  /** Construct the sequence. */
  public A361924() {
    super(1);
  }

  private Z mN = Z.ZERO;
  @Override
  public Z next() {
    while (true) {
      mN = mN.add(1);
      final List<Z> weights = A361923.totients(mN);
      if (new HashSet<>(weights).size() == weights.size()) {
        return mN;
      }
    }
  }
}
