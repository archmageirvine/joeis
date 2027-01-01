package irvine.oeis.a113;

import java.util.Arrays;

import irvine.oeis.PartitionStatisticTriangle;

/**
 * A113686 Triangular array T(n,k)=number of partitions of n in which sum of even parts is k, for k=0,1,...n; n&gt;=0.
 * @author Gregory Morse
 */
public class A113686 extends PartitionStatisticTriangle {

  /** Construct the sequence. */
  public A113686() {
    super(0, false, (n, p) -> Arrays.stream(p).filter(k -> (k & 1) == 0).sum());
  }
}
