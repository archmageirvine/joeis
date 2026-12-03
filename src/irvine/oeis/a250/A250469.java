package irvine.oeis.a250;

import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

import irvine.factor.prime.Fast;
import irvine.math.function.Functions;
import irvine.math.z.Z;
import irvine.oeis.Sequence;
import irvine.oeis.Sequence1;
import irvine.oeis.a078.A078898;

/**
 * A250469 Preserve rank within the class of integers with a given least prime factor, and advance that prime.
 * @author Gregory Morse
 */
public class A250469 extends Sequence1 {

  private final Sequence mRank = new A078898().skip(1);
  private final Fast mPrime = new Fast();
  private final Map<Z, List<Z>> mClasses = new HashMap<>();
  private Z mN = Z.ZERO;

  @Override
  public Z next() {
    mN = mN.add(1);
    final int r = mRank.next().intValueExact();
    if (Z.ONE.equals(mN)) {
      return Z.ONE;
    }
    final Z p = mPrime.nextPrime(Functions.LPF.z(mN));
    final List<Z> members = mClasses.computeIfAbsent(p, k -> new ArrayList<>());
    if (members.size() < r) {
      Z m = members.isEmpty() ? p : members.get(members.size() - 1).add(p);
      while (members.size() < r) {
        if (Functions.LPF.z(m).equals(p)) {
          members.add(m);
        }
        m = m.add(p);
      }
    }
    return members.get(r - 1);
  }
}
