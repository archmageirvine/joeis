package irvine.oeis.a364;

import irvine.math.function.Functions;
import irvine.math.partition.DistinctPartsPartition;
import irvine.math.z.Z;
import irvine.oeis.LambdaSequence;

/**
 * A364909 Number of ways to write n as a nonnegative linear combination of a strict integer composition of n.
 * @author Gregory Morse
 */
public class A364909 extends LambdaSequence {

  /** Construct the sequence. */
  public A364909() {
    super(0, n -> {
      if (n == 0) {
        return Z.ONE;
      }
      final int m = Math.toIntExact(n);
      return DistinctPartsPartition.iterate(m, Z.ZERO, (s, p) -> s.add(A364906.ways(p, m)[m].multiply(Functions.FACTORIAL.z(p.length))));
    });
  }
}
