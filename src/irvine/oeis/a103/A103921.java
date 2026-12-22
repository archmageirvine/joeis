package irvine.oeis.a103;

import irvine.math.Comparators;
import irvine.math.z.Z;
import irvine.oeis.OrderedPartitionProfile;
import java.util.Arrays;

/**
 * A103921 Irregular triangle T(n,m) (n &gt;= 0) read by rows: row n lists numbers of distinct parts of partitions of n in Abramowitz-Stegun order.
 * @author Gregory Morse
 */
public class A103921 extends OrderedPartitionProfile {

  /** Construct the sequence. */
  public A103921() {
    super(0, Comparators.ABRAHAM_STEGUN, false, p -> Z.valueOf(Arrays.stream(p).distinct().count()));
  }
}
