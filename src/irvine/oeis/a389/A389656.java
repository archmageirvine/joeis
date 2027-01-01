package irvine.oeis.a389;

import java.util.Arrays;

import irvine.math.partition.DistinctPartsPartition;
import irvine.math.z.Z;
import irvine.oeis.triangle.BaseTriangle;

/**
 * A389656 Triangle read by rows: T(n,k) is the number of partitions of n into distinct parts containing the number of parts with rank k.
 * @author Gregory Morse
 */
public class A389656 extends BaseTriangle {

  /** Construct the sequence. */
  public A389656() {
    super(1, 1, 0);
  }

  @Override
  public Z triangleElement(final int n, final int k) {
    return DistinctPartsPartition.count(n, p -> p[0] - p.length == k && Arrays.stream(p).anyMatch(i -> i == p.length));
  }
}
