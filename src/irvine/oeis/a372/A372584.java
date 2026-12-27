package irvine.oeis.a372;

import irvine.math.z.Z;
import irvine.math.z.ZUtils;
import irvine.oeis.LambdaSequence;

/**
 * A372584 a(n) = number of odd digits in odd positions in the decimal expansion of n, where position 1 is the least significant digit.
 * @author Gregory Morse
 */
public class A372584 extends LambdaSequence {

  /** Construct the sequence. */
  public A372584() {
    super(0, n -> Z.valueOf(ZUtils.iterate(n, 0L, (s, d, e) -> s + ((e & 1) == 0 ? d & 1 : 0))));
  }
}
