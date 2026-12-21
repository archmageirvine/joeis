package irvine.math.partition;

import java.util.HashSet;
import java.util.Set;

import irvine.factor.factor.Jaguar;
import irvine.math.function.Functions;
import irvine.math.z.Z;

/**
 * Connectivity of a partition by shared prime divisors or shared binary digits.
 * @author Gregory Morse
 */
public final class PartitionConnectivity {

  private PartitionConnectivity() { }

  private static boolean connected(final int[] p, final boolean binary, final int skip) {
    final int size = skip < 0 ? p.length : p.length - 1;
    if (size <= 1) {
      return size == 1;
    }
    final boolean[] seen = new boolean[p.length];
    final int[] queue = new int[size];
    queue[0] = skip == 0 ? 1 : 0;
    seen[queue[0]] = true;
    int end = 1;
    for (int k = 0; k < end; ++k) {
      final int v = p[queue[k]];
      for (int j = 0; j < p.length; ++j) {
        if (j != skip && !seen[j] && (binary ? (v & p[j]) != 0 : Functions.GCD.i(v, p[j]) > 1)) {
          seen[j] = true;
          queue[end++] = j;
        }
      }
    }
    return end == size;
  }

  /** Test connectivity by common prime divisors. */
  public static boolean connected(final int[] p) {
    return connected(p, false, -1);
  }

  /** Test connectivity by common set bits. */
  public static boolean carryConnected(final int[] p) {
    return connected(p, true, -1);
  }

  /** Test connectivity before and after the removal of any one part. */
  public static boolean twoEdgeConnected(final int[] p) {
    if (p.length < 2 || !connected(p)) {
      return false;
    }
    for (int k = 0; k < p.length; ++k) {
      if (!connected(p, false, k)) {
        return false;
      }
    }
    return true;
  }

  /** Test that distinct parts are incomparable by divisibility or by inclusion of set bits. */
  public static boolean antichain(final int[] p, final boolean binary) {
    for (int i = 1; i < p.length; ++i) {
      for (int j = 0; j < i; ++j) {
        final int u = Math.min(p[i], p[j]);
        final int v = Math.max(p[i], p[j]);
        if (u != v && (binary ? (u & v) == u : v % u == 0)) {
          return false;
        }
      }
    }
    return true;
  }

  /** Sum of the numbers of distinct prime factors minus the number of parts and the size of the union. */
  public static int density(final int[] p) {
    final Set<Z> primes = new HashSet<>();
    int density = -p.length;
    for (final int v : p) {
      for (final Z q : Jaguar.factor(v).toZArray()) {
        if (!primes.add(q)) {
          ++density;
        }
      }
    }
    return density;
  }
}
