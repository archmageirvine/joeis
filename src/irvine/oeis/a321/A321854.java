package irvine.oeis.a321;

import java.util.Arrays;
import java.util.Map;
import java.util.TreeMap;

import irvine.math.function.Functions;
import irvine.math.partition.IntegerPartition;
import irvine.math.partition.PartitionDiagramCounts;
import irvine.math.partition.PrimeIndexProfiles;
import irvine.math.z.Z;
import irvine.oeis.a000.A000027;
import irvine.oeis.partition.PrimeIndexRows;

/**
 * A321854 Irregular triangle where T(H(u),H(v)) is the number of ways to partition the Young diagram of u into vertical sections whose sizes are the parts of v, where H is Heinz number.
 * @author Gregory Morse
 */
public class A321854 extends PrimeIndexRows {
  /** Construct the sequence. */
  public A321854() {
    super(1, new A000027(), A321854::row);
  }

  private static Z[] row(final Z n) {
    final int[] shape = Arrays.stream(PrimeIndexProfiles.parts(n)).mapToInt(Z::intValueExact).toArray();
    final IntegerPartition partitions = new IntegerPartition(Arrays.stream(shape).sum());
    final Map<Z, Z> values = new TreeMap<>();
    int[] p;
    while ((p = partitions.next()) != null) {
      Z heinz = Z.ONE;
      for (final int j : p) {
        heinz = heinz.multiply(Functions.PRIME.z(j));
      }
      values.put(heinz, PartitionDiagramCounts.vertical(shape, p));
    }
    return values.values().toArray(new Z[0]);
  }
}
