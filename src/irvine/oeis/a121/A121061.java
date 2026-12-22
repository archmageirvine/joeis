package irvine.oeis.a121;

import irvine.math.function.Functions;
import irvine.math.z.Z;
import irvine.oeis.FilterSequence;
import irvine.oeis.LambdaSequence;

/**
 * A121061 Numbers k such that k-th partition number A000041(k) is a 3-almost prime (A014612).
 * @author Gregory Morse
 */
public class A121061 extends FilterSequence {

  /** Construct the sequence. */
  public A121061() {
    super(1, new LambdaSequence(1, Z::valueOf), n -> Functions.BIG_OMEGA.z(Functions.PARTITIONS.z(n)).equals(Z.valueOf(3)));
  }
}
