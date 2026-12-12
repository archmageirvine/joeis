package irvine.oeis.a181;

import irvine.math.function.Functions;
import irvine.math.partition.IntegerPartition;
import irvine.math.z.Z;
import irvine.oeis.Sequence1;

/**
 * A181949 Weighted sum of all cyclic subgroups of the Symmetric Group.
 * @author Gregory Morse
 */
public class A181949 extends Sequence1 {

  private final boolean mAlternating;
  private int mN = 0;

  /** Construct the sequence. */
  public A181949() {
    this(false);
  }

  /**
   * Construct the weighted count.
   * @param alternating restrict to even permutations
   */
  protected A181949(final boolean alternating) {
    mAlternating = alternating;
  }

  @Override
  public Z next() {
    final IntegerPartition partitions = new IntegerPartition(++mN);
    final Z factorial = Functions.FACTORIAL.z(mN);
    Z total = Z.ZERO;
    int[] parts;
    while ((parts = partitions.next()) != null) {
      if (!mAlternating || ((mN - parts.length) & 1) == 0) {
        Z order = Z.ONE;
        Z centralizer = Z.ONE;
        for (int k = 0; k < parts.length;) {
          final int length = parts[k];
          int j = k + 1;
          while (j < parts.length && parts[j] == length) {
            ++j;
          }
          order = order.lcm(length);
          centralizer = centralizer.multiply(Z.valueOf(length).pow(j - k)).multiply(Functions.FACTORIAL.z(j - k));
          k = j;
        }
        total = total.add(factorial.divide(centralizer).divide(Functions.PHI.z(order)).multiply(order));
      }
    }
    return total;
  }
}
