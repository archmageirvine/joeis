package irvine.oeis.a229;

import java.util.ArrayList;
import java.util.List;
import java.util.TreeSet;

import irvine.factor.prime.Fast;
import irvine.math.function.Functions;
import irvine.math.z.Z;
import irvine.oeis.Sequence1;

/**
 * A229309 Primitive numbers in A229305.
 * @author Gregory Morse
 */
public class A229309 extends Sequence1 {

  private final Fast mPrime = new Fast();
  private final TreeSet<Z> mPending = new TreeSet<>();
  private final List<Z> mPrimitive = new ArrayList<>();
  private final int mC;
  private long mP = 2;

  protected A229309(final int c) {
    mC = c;
  }

  /** Construct the sequence. */
  public A229309() {
    this(42);
  }

  @Override
  public Z next() {
    // For m = c*n, von Staudt gives -sum(m/p : p | m, p-1 | m) modulo m.
    // The primes dividing c contribute n modulo m. Extra primes cannot cancel
    // (clear denominators), and each forces p*(p-1)/gcd(c,p-1) to divide n.
    while (true) {
      while (mPending.isEmpty() || Z.valueOf(mP).multiply(mP - 1).compareTo(mPending.first().multiply(mC)) <= 0) {
        if (mC % mP != 0) {
          mPending.add(Z.valueOf(mP).multiply((mP - 1) / Functions.GCD.l(mC, mP - 1)));
        }
        mP = mPrime.nextPrime(mP);
      }
      final Z candidate = mPending.pollFirst();
      if (mPrimitive.stream().noneMatch(d -> candidate.mod(d).isZero())) {
        mPrimitive.add(candidate);
        return candidate;
      }
    }
  }
}
