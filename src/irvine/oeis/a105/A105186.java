package irvine.oeis.a105;

import irvine.math.z.Z;
import irvine.math.z.ZUtils;
import irvine.oeis.LambdaSequence;

/**
 * A105186 Replace odd-positioned digits with 0 in ternary representation of n.
 * @author Gregory Morse
 */
public class A105186 extends LambdaSequence {

  /** Construct the sequence. */
  public A105186() {
    super(0, n -> ZUtils.iterate(n, 9, Z.ZERO, (s, d, e) -> s.add(Z.valueOf(9).pow(e).multiply(d % 3))));
  }
}
