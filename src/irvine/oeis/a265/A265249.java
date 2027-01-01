package irvine.oeis.a265;

import java.util.Arrays;

import irvine.math.z.Z;
import irvine.oeis.PartitionStatisticRows;

/**
 * A265249 Triangle read by rows: T(n,k) is the number of partitions of n having k parts strictly between the smallest and the largest part (n&gt;=1, k&gt;=0).
 * @author Gregory Morse
 */
public class A265249 extends PartitionStatisticRows {

  /** Construct the sequence. */
  public A265249() {
    super(1, 1, false, p -> Z.valueOf(Arrays.stream(p).filter(k -> k < p[0] && k > p[p.length - 1]).count()));
  }
}
