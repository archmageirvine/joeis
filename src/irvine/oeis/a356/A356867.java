package irvine.oeis.a356;

import java.util.HashSet;
import java.util.Set;

import irvine.factor.prime.Fast;
import irvine.math.z.Z;
import irvine.oeis.memory.MemorySequence;

/**
 * A356867 Sycamore's Doudna variant D(3).
 * @author Gregory Morse
 */
public class A356867 extends MemorySequence {

  private final Fast mPrimes = new Fast();
  private final Set<Z> mUsed = new HashSet<>();
  private int mPower = 1;

  /** Construct the sequence. */
  public A356867() {
    super(1);
  }

  @Override
  protected Z computeNext() {
    final int n = size() + 1;
    if (3L * mPower == n) {
      mPower = n;
    }
    final int k = n - mPower;
    if (k == 0) {
      final Z value = Z.valueOf(n);
      mUsed.add(value);
      return value;
    }
    final Z seed = a(k);
    Z p = Z.TWO;
    while (true) {
      final Z candidate = seed.multiply(p);
      if (mUsed.add(candidate)) {
        return candidate;
      }
      p = Z.TWO.equals(p) ? Z.FIVE : mPrimes.nextPrime(p);
    }
  }
}
