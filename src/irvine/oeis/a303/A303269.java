package irvine.oeis.a303;

import irvine.math.z.Z;
import irvine.math.z.ZUtils;
import irvine.oeis.LambdaSequence;

/**
 * A303269 Sum of squares of odd digits minus sum of squares of even digits of n.
 * @author Gregory Morse
 */
public class A303269 extends LambdaSequence {

  /** Construct the sequence. */
  public A303269() {
    super(0, n -> Z.valueOf(ZUtils.iterate(n, 0L, (s, d, e) -> s + ((d & 1) == 0 ? -d * d : d * d))));
  }
}
