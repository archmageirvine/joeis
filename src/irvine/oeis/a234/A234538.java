package irvine.oeis.a234;

import irvine.math.z.Z;
import irvine.math.z.ZUtils;
import irvine.oeis.LambdaSequence;

/**
 * A234538 (Number of positive digits of n written in base 3) modulo 3.
 * @author Gregory Morse
 */
public class A234538 extends LambdaSequence {

  /** Construct the sequence. */
  public A234538() {
    super(0, n -> Z.valueOf(ZUtils.iterate(n, 3, 0L, (s, d, e) -> s + (d == 0 ? 0 : 1)) % 3));
  }
}
