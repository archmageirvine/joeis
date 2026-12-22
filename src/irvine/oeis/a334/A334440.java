package irvine.oeis.a334;

import irvine.math.Comparators;
import irvine.math.z.Z;
import irvine.oeis.OrderedPartitionProfile;
import java.util.Arrays;

/**
 * A334440 Irregular triangle T(n,k) read by rows: row n lists numbers of distinct parts of the n-th integer partition in Abramowitz-Stegun (sum/length/lex) order.
 * @author Gregory Morse
 */
public class A334440 extends OrderedPartitionProfile {

  /** Construct the sequence. */
  public A334440() {
    super(0, Comparators.INCREASING_LENGTH_DECREASING_VALUE, false,
            p -> Z.valueOf(Arrays.stream(p).distinct().count()));
  }
}
