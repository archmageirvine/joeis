package irvine.oeis.a347;

import java.util.Arrays;
import java.util.TreeSet;

import irvine.math.Comparators;
import irvine.math.partition.IntegerPartition;
import irvine.math.z.Binomial;
import irvine.math.z.Z;
import irvine.oeis.Sequence1;

/**
 * A347485 Irregular triangle read by rows: T(n, k) is the q-multinomial coefficient defined by the k-th partition of n in Abramowitz-Stegun order, evaluated at q = 2.
 * @author Gregory Morse
 */
public class A347485 extends Sequence1 {

  private final TreeSet<int[]> mA = new TreeSet<>(Comparators.ABRAHAM_STEGUN);
  private final int mQ;
  private int mN = 0;

  /**
   * Construct the sequence.
   * @param q evaluation point
   */
  protected A347485(final int q) {
    mQ = q;
  }

  /** Construct the sequence. */
  public A347485() {
    this(2);
  }

  @Override
  public Z next() {
    if (mA.isEmpty()) {
      final IntegerPartition part = new IntegerPartition(++mN);
      int[] p;
      while ((p = part.next()) != null) {
        mA.add(Arrays.copyOf(p, p.length));
      }
    }
    int left = mN;
    Z product = Z.ONE;
    for (final int r : mA.pollFirst()) {
      product = product.multiply(Binomial.gaussianBinomial(left, Math.min(r, left - r), mQ));
      left -= r;
    }
    return product;
  }
}
