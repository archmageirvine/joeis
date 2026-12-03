package irvine.oeis.a109;

import irvine.math.z.Z;
import irvine.math.z.ZUtils;
import irvine.oeis.a001.A001477;
import irvine.oeis.transform.SimpleTransformSequence;

/**
 * A109381 Maximum digit of n^2 written in factorial base.
 * @author Gregory Morse
 */
public class A109381 extends SimpleTransformSequence {

  /** Construct the sequence. */
  public A109381() {
    super(0, new A001477(), n -> ZUtils.factorialBaseList(n.square()).stream().max(Z::compareTo).orElse(Z.ZERO));
  }
}
