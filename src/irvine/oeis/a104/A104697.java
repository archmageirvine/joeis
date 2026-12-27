package irvine.oeis.a104;

import irvine.math.z.Z;
import irvine.math.z.ZUtils;
import irvine.oeis.LambdaSequence;

/**
 * A104697 Rearrangement of positive integers: change even digits d to 10-d.
 * @author Gregory Morse
 */
public class A104697 extends LambdaSequence {

  /** Construct the sequence. */
  public A104697() {
    super(1, n -> ZUtils.iterate(n, Z.ZERO, (v, d, k) -> v.add(Z.TEN.pow(k).multiply((d & 1) == 0 ? 10 - d : d))));
  }
}
