package irvine.oeis.a275;

import java.util.ArrayList;
import java.util.List;

import irvine.math.function.Functions;
import irvine.math.z.Z;
import irvine.oeis.Sequence1;

/**
 * A275468 Least k such that d(k*n^2) = d(n*k^2) where d = A000005.
 * @author Gregory Morse
 */
public class A275468 extends Sequence1 {

  private final List<Integer> mLeast = new ArrayList<>();
  private int mN = 0;

  /** Construct the sequence. */
  public A275468() {
    mLeast.add(0);
    mLeast.add(Integer.MAX_VALUE);
  }

  private boolean matches(final int k) {
    int a = mN;
    int b = k;
    long left = 1;
    long right = 1;
    // A prime with exponents i in n and j in k contributes 2i+j+1 and i+2j+1.
    while (a > 1 || b > 1) {
      final int p = Math.min(mLeast.get(a), mLeast.get(b));
      int i = 0;
      int j = 0;
      while (a % p == 0) {
        a /= p;
        ++i;
      }
      while (b % p == 0) {
        b /= p;
        ++j;
      }
      left *= 2L * i + j + 1;
      right *= i + 2L * j + 1;
    }
    return left == right;
  }

  @Override
  public Z next() {
    if (++mN > 1) {
      mLeast.add(Functions.LPF.i(mN));
    }
    int k = 1;
    while (!matches(k)) {
      ++k;
    }
    return Z.valueOf(k);
  }
}
