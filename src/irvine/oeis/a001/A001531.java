package irvine.oeis.a001;

import irvine.math.function.Functions;
import irvine.math.partition.IntegerPartition;
import irvine.math.partition.PartitionUtils;
import irvine.math.z.Z;
import irvine.oeis.AbstractSequence;

/**
 * A001531 Number of self-dual Boolean functions of n variables that are distinct under complementation/permutation.
 * @author Gregory Morse
 */
public class A001531 extends AbstractSequence {

  private final int mQ;
  private int mN = 0;

  protected A001531(final int offset, final int q) {
    super(offset);
    mQ = q;
  }

  /** Construct the sequence. */
  public A001531() {
    this(0, 2);
  }

  // A self-dual coloring satisfies f(x + c) = f(x) + c. If a power of
  // the input permutation takes x to x + c for nonzero c, none is fixed.
  private Z fixed(final int[] parts, final int[] shifts, final int order) {
    Z sum = Z.ZERO;
    for (int k = 1; k <= order; ++k) {
      for (int c = 0; c < mQ; ++c) {
        int cycles = 0;
        for (int i = 0; i < parts.length; ++i) {
          final int g = Functions.GCD.i(parts[i], k);
          // The shift around each of the g subcycles must vanish.
          if ((shifts[i] * (k / g) - c * (parts[i] / g)) % mQ != 0) {
            cycles = 0;
            break;
          }
          cycles += g;
        }
        if (cycles != 0) {
          if (c != 0) {
            return Z.ZERO;
          }
          sum = sum.add(Z.valueOf(mQ).pow(cycles));
        }
      }
    }
    // Burnside on inputs, then one free color per bundle of q orbits.
    return Z.valueOf(mQ).pow(sum.divide((long) mQ * order).longValueExact());
  }

  private Z shiftedSum(final int[] parts, final int[] shifts, final int i, final int order) {
    if (i == parts.length) {
      return fixed(parts, shifts, order);
    }
    Z sum = Z.ZERO;
    for (int j = 0; j < mQ; ++j) {
      shifts[i] = j;
      sum = sum.add(shiftedSum(parts, shifts, i + 1, order));
    }
    return sum;
  }

  @Override
  public Z next() {
    final IntegerPartition ip = new IntegerPartition(++mN);
    final Z factorial = Functions.FACTORIAL.z(mN);
    final int[] counts = new int[mN + 1];
    Z sum = Z.ZERO;
    int[] parts;
    while ((parts = ip.next()) != null) {
      int order = 1;
      for (final int t : parts) {
        order = Functions.LCM.i(order, t);
      }
      IntegerPartition.toCountForm(parts, counts);
      // Only the total shift modulo q on each coordinate cycle matters.
      final Z weight = factorial.divide(PartitionUtils.per(counts)).multiply(Z.valueOf(mQ).pow(mN - parts.length));
      sum = sum.add(weight.multiply(shiftedSum(parts, new int[parts.length], 0, mQ * order)));
    }
    return sum.divide(factorial.multiply(Z.valueOf(mQ).pow(mN)));
  }
}
