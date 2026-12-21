package irvine.oeis;

import java.util.Arrays;

import irvine.math.function.Functions;
import irvine.math.partition.IntegerPartition;
import irvine.math.z.Z;

/**
 * Moments of standard Young tableau counts over all straight shapes.
 * @author Gregory Morse
 */
public final class TableauShapeMoments {

  private TableauShapeMoments() { }

  /**
   * Compute the specified power sum of tableau counts.
   * @param n number of cells
   * @param power exponent of the tableau count
   * @return the moment
   */
  public static Z a(final int n, final int power) {
    if (n == 0) {
      return Z.ONE;
    }
    if (power == 0) {
      return Functions.PARTITIONS.z(n);
    }
    if (power == 2) {
      return Functions.FACTORIAL.z(n);
    }
    final IntegerPartition partitions = new IntegerPartition(n);
    Z total = Z.ZERO;
    int[] shape;
    while ((shape = partitions.next()) != null) {
      final int cmp = shape[0] != shape.length ? Integer.compare(shape[0], shape.length)
        : Arrays.compare(shape, IntegerPartition.dual(shape));
      if (cmp >= 0) {
        final Z value = IntegerPartition.numStandardYoungTableaux(shape).pow(power);
        total = total.add(cmp == 0 ? value : value.multiply2());
      }
    }
    return total;
  }

  /**
   * Hook product for the partition with the specified Heinz number.
   * @param n Heinz number
   * @return product of cell hook lengths
   */
  public static Z heinzHookProduct(final long n) {
    final int[] shape = HeinzPartitionSequence.partition(n);
    return Functions.FACTORIAL.z(Functions.SUM.l(shape)).divide(IntegerPartition.numStandardYoungTableaux(shape));
  }
}
