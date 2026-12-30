package irvine.oeis.a277;

import irvine.math.function.Functions;
import irvine.math.partition.IntegerPartition;
import irvine.math.z.Z;
import irvine.oeis.Sequence1;

/**
 * A277839 Number of finite automata with n states, n input symbols and one output symbol.
 * @author Gregory Morse
 */
public class A277839 extends Sequence1 {

  private final int mOutputs;
  private int mN = 0;

  /** Construct the sequence. */
  public A277839() {
    this(1);
  }

  /**
   * Construct the sequence for a given output alphabet.
   * @param outputs number of output symbols
   */
  protected A277839(final int outputs) {
    mOutputs = outputs;
  }

  private static int fixed(final int[] cycles, final int power) {
    int count = 0;
    for (final int k : cycles) {
      if (power % k == 0) {
        count += k;
      }
    }
    return count;
  }

  // Each orbit of state-input pairs can map to any state-output pair
  // fixed by the corresponding power of the permutation.
  private static Z count(final int[] states, final int[] inputs, final int[] outputs) {
    Z product = Z.ONE;
    for (final int s : states) {
      for (final int i : inputs) {
        final int g = Functions.GCD.i(s, i);
        final int len = s / g * i;
        final long choices = (long) fixed(states, len) * fixed(outputs, len);
        if (choices == 0) {
          return Z.ZERO;
        }
        product = product.multiply(Z.valueOf(choices).pow(g));
      }
    }
    return product.multiply(IntegerPartition.permCount(outputs));
  }

  @Override
  public Z next() {
    ++mN;
    final Z sum = IntegerPartition.iterate(mN, Z.ZERO, (a, s) -> a.add(IntegerPartition.permCount(s).multiply(
      IntegerPartition.iterate(mN, Z.ZERO, (b, i) -> b.add(IntegerPartition.permCount(i).multiply(
        IntegerPartition.iterate(mOutputs, Z.ZERO, (c, o) -> c.add(count(s, i, o)))))))));
    return sum.divide(Functions.FACTORIAL.z(mN).square()).divide(Functions.FACTORIAL.z(mOutputs));
  }
}
