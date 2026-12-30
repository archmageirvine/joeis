package irvine.oeis.a327;

import java.util.Arrays;

import irvine.math.function.Functions;
import irvine.math.z.Binomial;
import irvine.math.z.Z;
import irvine.oeis.OrderedPartitionProfile;

/**
 * A327022 Partition triangle read by rows. Number of ordered set partitions of the set {1, 2, ..., 2*n} with all block sizes divisible by 2.
 * @author Gregory Morse
 */
public class A327022 extends OrderedPartitionProfile {

  /**
   * Construct the partition triangle.
   * @param scale block size multiplier
   */
  protected A327022(final int scale) {
    // Follow the displayed rows: group by length before applying A080577 within each group.
    super(0, (a, b) -> a.length == b.length ? Arrays.compare(b, a) : Integer.compare(a.length, b.length), false, p -> {
      final int[] sizes = Arrays.stream(p).map(x -> scale * x).toArray();
      Z count = Binomial.multinomial(Arrays.stream(sizes).sum(), sizes).multiply(Functions.FACTORIAL.z(p.length));
      int run = 1;
      for (int i = 1; i < p.length; ++i) {
        run = p[i] == p[i - 1] ? run + 1 : 1;
        count = count.divide(run);
      }
      return count;
    });
  }

  /** Construct the sequence. */
  public A327022() {
    this(2);
  }
}
