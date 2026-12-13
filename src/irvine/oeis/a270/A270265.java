package irvine.oeis.a270;

import java.util.ArrayList;
import java.util.List;
import java.util.TreeMap;

import irvine.factor.prime.Fast;
import irvine.math.group.ReducedTotientRange;
import irvine.math.z.InverseEuler;
import irvine.math.z.Z;
import irvine.oeis.Sequence1;

/**
 * A270265 Numbers that are values of the totient function (A002202) but not of the reduced totient function (A002174).
 * @author Gregory Morse
 */
public class A270265 extends Sequence1 {

  private final Fast mPrime = new Fast();
  private final TreeMap<Z, List<Z>> mQueue = new TreeMap<>();
  private Z mP = Z.THREE;

  private void insert(final Z index, final Z step) {
    mQueue.computeIfAbsent(index, k -> new ArrayList<>()).add(step);
  }

  @Override
  public Z next() {
    while (true) {
      final Z square = mP.square();
      if (mQueue.isEmpty() || square.compareTo(mQueue.firstKey()) <= 0) {
        insert(square, square);
        mP = mPrime.nextPrime(mP);
      } else {
        final var head = mQueue.pollFirstEntry();
        for (final Z step : head.getValue()) {
          insert(head.getKey().add(step), step);
        }
        // A totient not divisible by 4 uses at most one odd-prime
        // component. If its odd part is squarefree, the lcm of all
        // local orders supplies that odd part. In either case its
        // power of 2 can be supplied by a separate 2-power modulus.
        final Z n = head.getKey().shiftLeft(2);
        if (!ReducedTotientRange.contains(n) && !InverseEuler.inversePhi(n).isEmpty()) {
          return n;
        }
      }
    }
  }
}
