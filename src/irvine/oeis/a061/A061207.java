package irvine.oeis.a061;

import java.util.Arrays;
import java.util.HashMap;
import java.util.Map;

import irvine.math.function.Functions;
import irvine.math.partition.IntegerPartition;
import irvine.math.z.Z;
import irvine.oeis.gf.LogarithmicDerivative;

/**
 * A061207 Number of subgroups of index n of the braid group on 3 strands &lt;a,b|aba=bab&gt;= &lt;c,d|c^2=d^3&gt;, the fundamental group of the complement of a trefoil knot.
 * @author Gregory Morse
 */
public class A061207 extends LogarithmicDerivative {

  // A cycle of length k splits into gcd(k, power) equal cycles.
  private static String type(final int[] p, final int n, final int power) {
    final int[] counts = new int[n + 1];
    for (final int k : p) {
      final int g = Functions.GCD.i(k, power);
      counts[k / g] += g;
    }
    return Arrays.toString(counts);
  }

  private static Z actions(final int n) {
    // Count homomorphisms to S_n by the common cycle type of c^2 and d^3.
    final Map<String, Z> squares = new HashMap<>();
    final Map<String, Z> cubes = new HashMap<>();
    final IntegerPartition part = new IntegerPartition(n);
    int[] p;
    while ((p = part.next()) != null) {
      final Z size = IntegerPartition.permCount(p);
      squares.merge(type(p, n, 2), size, Z::add);
      cubes.merge(type(p, n, 3), size, Z::add);
    }
    final IntegerPartition types = new IntegerPartition(n);
    Z total = Z.ZERO;
    while ((p = types.next()) != null) {
      final String key = type(p, n, 1);
      total = total.add(squares.getOrDefault(key, Z.ZERO).multiply(cubes.getOrDefault(key, Z.ZERO)).divide(IntegerPartition.permCount(p)));
    }
    return total.divide(Functions.FACTORIAL.z(n));
  }

  /** Construct the sequence. */
  public A061207() {
    super(1, (n, sum) -> actions(n));
  }
}
