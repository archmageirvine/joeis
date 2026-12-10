package irvine.oeis.a369;

import java.util.Collections;

import irvine.factor.prime.Fast;
import irvine.factor.util.ArithmeticDerivativeBlock;
import irvine.math.function.PrimorialBase;
import irvine.math.z.Z;
import irvine.oeis.Sequence1;

/**
 * A369639 Numbers k, not squarefree, such that the maximum digit in the primorial base representation of k' is &lt;= 3, where k' stands for the arithmetic derivative of k, A003415.
 * @author Gregory Morse
 */
public class A369639 extends Sequence1 {

  private static final int BLOCK_SIZE = 1 << 16;
  private static final long[] RADICES = radices();

  private final ArithmeticDerivativeBlock mBlock = new ArithmeticDerivativeBlock(BLOCK_SIZE);
  private long mStart = 1 - BLOCK_SIZE;
  private int mPosition = BLOCK_SIZE;

  private static long[] radices() {
    final Fast prime = new Fast();
    final long[] radices = new long[Long.SIZE];
    long p = 1;
    for (int k = 0; k < radices.length; ++k) {
      p = prime.nextPrime(p);
      radices[k] = p;
    }
    return radices;
  }

  private boolean accept(final int k) {
    long d = mBlock.longValue(k);
    if (d < 0) {
      return Collections.max(PrimorialBase.primorialBaseList(mBlock.value(k))).compareTo(Z.THREE) <= 0;
    }
    for (int j = 0; d > 0; ++j) {
      if (d % RADICES[j] > 3) {
        return false;
      }
      d /= RADICES[j];
    }
    return true;
  }

  @Override
  public Z next() {
    while (true) {
      if (mPosition == BLOCK_SIZE) {
        mStart = Math.addExact(mStart, BLOCK_SIZE);
        mBlock.sieve(mStart);
        mPosition = 0;
      }
      final int k = mPosition++;
      if (!mBlock.isSquareFree(k) && accept(k)) {
        return Z.valueOf(mStart + k);
      }
    }
  }
}
