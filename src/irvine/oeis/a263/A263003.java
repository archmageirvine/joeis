package irvine.oeis.a263;

import irvine.math.Comparators;
import irvine.math.function.Functions;
import irvine.math.partition.IntegerPartition;
import irvine.oeis.OrderedPartitionProfile;
import java.util.Arrays;

/**
 * A263003 Partition array for the products of the hook lengths of Ferrers (Young) diagrams corresponding to the partitions of n, written in Abramowitz-Stegun order.
 * @author Gregory Morse
 */
public class A263003 extends OrderedPartitionProfile {

  /** Construct the sequence. */
  public A263003() {
    super(0, Comparators.ABRAHAM_STEGUN, false, p -> Functions.FACTORIAL.z(Arrays.stream(p).sum())
            .divide(IntegerPartition.numStandardYoungTableaux(p)));
  }
}
