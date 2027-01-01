package irvine.oeis.a222;

import java.util.HashMap;
import java.util.Map;

import irvine.factor.factor.Jaguar;
import irvine.math.function.Functions;
import irvine.math.z.Z;
import irvine.oeis.CollatzDiscoveries;
import irvine.oeis.Sequence1;

/**
 * A222294 Least k such that a term of the Collatz (3x+1) iteration of k is divisible by prime(n).
 * @author Gregory Morse
 */
public class A222294 extends Sequence1 {

  private final CollatzDiscoveries mNew = new CollatzDiscoveries();
  private final Map<Z, Z> mFirst = new HashMap<>();
  private int mN;
  private Z mK = Z.ZERO;

  @Override
  public Z next() {
    final Z prime = Functions.PRIME.z(++mN);
    while (!mFirst.containsKey(prime)) {
      mK = mK.add(1);
      for (final Z x : mNew.next()) {
        for (final Z p : Jaguar.factor(x).toZArray()) {
          if (p.compareTo(prime) >= 0) {
            mFirst.putIfAbsent(p, mK);
          }
        }
      }
    }
    return mFirst.remove(prime);
  }
}
