package irvine.oeis.a263;

import irvine.math.function.Functions;
import irvine.math.z.Z;
import irvine.oeis.LambdaSequence;

/**
 * A263847 a(n) = p(2*n)-p(2*n-2)-p(n) where p(n) are the partition numbers A000041(n).
 * @author Gregory Morse
 */
public class A263847 extends LambdaSequence {

  /** Construct the sequence. */
  public A263847() {
    super(1, n ->
      Functions.PARTITIONS.z(Z.TWO.multiply(n)).subtract(Functions.PARTITIONS.z(Z.TWO.multiply(n)
        .subtract(2))).subtract(Functions.PARTITIONS.z(n)));
  }
}
