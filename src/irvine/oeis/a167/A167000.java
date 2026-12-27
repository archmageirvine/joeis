package irvine.oeis.a167;

import java.util.ArrayList;
import java.util.List;

import irvine.math.series.SeriesRing;
import irvine.math.z.Z;
import irvine.oeis.Sequence0;

/**
 * A167000 G.f. A(x) satisfies: Sum_{n&gt;=0} log( A(2^n*x) )^n / n! = 1 + Sum_{n&gt;=0} 2^(2^n-n) * x^(2^n).
 * @author Gregory Morse
 */
public class A167000 extends Sequence0 {

  private final List<Z> mA = new ArrayList<>();
  private final int mBase;

  /**
   * Construct the sequence for a given dilation.
   * @param base dilation base
   */
  protected A167000(final int base) {
    mBase = base;
  }

  /** Construct the sequence. */
  public A167000() {
    this(2);
  }

  @Override
  public Z next() {
    final int n = mA.size();
    if (n == 0) {
      mA.add(Z.ONE);
      return Z.ONE;
    }
    int k = n;
    while (k % mBase == 0) {
      k /= mBase;
    }
    final Z exponent = Z.valueOf(mBase).pow(n);
    final Z target = k == 1 ? exponent.divide(n) : Z.ZERO;
    // In [x^n] A(x)^(base^n), the unknown coefficient occurs linearly.
    final Z known = SeriesRing.SZ.powE(SeriesRing.SZ.create(mA), exponent).coeff(n);
    final Z t = target.subtract(known).divide(exponent);
    mA.add(t);
    return t;
  }
}
