package irvine.oeis.a127;

import irvine.math.function.Functions;
import irvine.math.z.Z;
import irvine.oeis.FilterSequence;
import irvine.oeis.LambdaSequence;

/**
 * A127700 Numbers n such that partition number of n^2 is even.
 * @author Gregory Morse
 */
public class A127700 extends FilterSequence {

  /** Construct the sequence. */
  public A127700() {
    super(1, new LambdaSequence(1, Z::valueOf), n -> Functions.PARTITIONS.z(n.square()).isEven());
  }
}
