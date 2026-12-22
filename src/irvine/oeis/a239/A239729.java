package irvine.oeis.a239;

import java.util.Arrays;

import irvine.math.partition.IntegerPartition;
import irvine.math.z.Z;
import irvine.oeis.LambdaSequence;

/**
 * A239729 Number of partitions p of n such that if h = min(p), then h is an (h,2)-separator of p; see Comments.
 * @author Gregory Morse
 */
public class A239729 extends LambdaSequence {

  /** Construct the sequence. */
  public A239729() {
    super(1,
      n ->
      IntegerPartition.count(Math.toIntExact(n), p -> p.length > 0 && (Z.valueOf(2).multiply(Z.valueOf(Arrays.stream(p).filter(v -> v == p[p.length - 1]).count())).compareTo(Z.valueOf(p.length).add(Z.valueOf(1))) == 0)));
  }
}
