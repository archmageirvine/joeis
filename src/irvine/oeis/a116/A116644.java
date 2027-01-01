package irvine.oeis.a116;

import irvine.math.function.Functions;
import irvine.oeis.triangle.PartitionStatisticTriangle;

/**
 * A116644 Triangle read by rows: T(n,k) is the number of partitions of n having exactly k doubletons (n&gt;=0, k&gt;=0). By a doubleton in a partition we mean an occurrence of a part exactly twice (the partition [4,(3,3),2,2,2,(1,1)] has two doubletons, shown between parentheses).
 * @author Gregory Morse
 */
public class A116644 extends PartitionStatisticTriangle {

  /** Construct the sequence. */
  public A116644() {
    super(0, 0, 0, 1, 1, 0, n -> (Functions.SQRT.i(4L * n + 1) - 1) / 2, true, (k, j) -> j == 2 ? 1 : 0);
  }
}
