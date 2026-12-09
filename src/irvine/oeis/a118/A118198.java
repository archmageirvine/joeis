package irvine.oeis.a118;

import irvine.oeis.DurfeePartitionStatistics;
import irvine.oeis.DurfeePartitionStatistics.Mode;
import irvine.oeis.triangle.LambdaTriangle;

/**
 * A118198 Triangle read by rows: T(n,k) is the number of partitions of n having k parts equal to the size of the Durfee square (0&lt;=k&lt;=n).
 * Durfee square (0&lt;=k&lt;=n).
 * @author Gregory Morse
 */
public class A118198 extends LambdaTriangle {

  /** Construct the sequence. */
  public A118198() {
    super(0, 0, 0, new DurfeePartitionStatistics(Mode.ALL)::sideMultiplicity);
  }
}
