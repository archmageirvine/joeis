package irvine.oeis.a361;

import java.util.HashSet;
import java.util.List;
import java.util.stream.Collectors;

import irvine.factor.factor.Jaguar;
import irvine.factor.util.InfinitaryAliquotSequence;
import irvine.math.z.Z;
import irvine.oeis.Sequence1;
import irvine.oeis.a091.A091732;

/**
 * A361923 Number of distinct values obtained when the infinitary totient function (A091732) is applied to the infinitary divisors of n.
 * @author Gregory Morse
 */
public class A361923 extends Sequence1 {

  private static final A091732 PHI = new A091732();
  private Z mN = Z.ZERO;

  static List<Z> totients(final Z n) {
    return InfinitaryAliquotSequence.infinitaryDivisors(Jaguar.factor(n)).stream().map(PHI::a).collect(Collectors.toList());
  }

  @Override
  public Z next() {
    mN = mN.add(1);
    return Z.valueOf(new HashSet<>(totients(mN)).size());
  }
}
