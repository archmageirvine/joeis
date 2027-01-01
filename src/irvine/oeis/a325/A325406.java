package irvine.oeis.a325;

import java.util.HashSet;
import java.util.Set;

import irvine.math.z.Z;
import irvine.oeis.PartitionStatisticTriangle;

/**
 * A325406 Triangle read by rows where T(n,k) is the number of reversed integer partitions of n with k distinct differences of any degree.
 * @author Gregory Morse
 */
public class A325406 extends PartitionStatisticTriangle {

  /**
   * Construct the sequence.
   * @param start least degree of differences to include
   */
  protected A325406(final int start) {
    super(0, false, (n, p) -> {
      final Set<Z> seen = new HashSet<>();
      final Z[] d = new Z[p.length];
      for (int j = 0; j < p.length; ++j) {
        d[j] = Z.valueOf(p[p.length - 1 - j]);
      }
      for (int i = 0; i < p.length; ++i) {
        for (int j = 0; j < p.length - i; ++j) {
          if (i >= start) {
            seen.add(d[j]);
          }
          if (j + 1 < p.length - i) {
            d[j] = d[j + 1].subtract(d[j]);
          }
        }
      }
      return seen.size() <= n ? seen.size() : -1;
    });
  }

  /** Construct the sequence. */
  public A325406() {
    this(0);
  }
}
