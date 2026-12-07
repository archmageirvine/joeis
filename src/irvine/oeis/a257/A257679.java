package irvine.oeis.a257;

import irvine.math.z.Z;
import irvine.math.z.ZUtils;
import irvine.oeis.a001.A001477;
import irvine.oeis.transform.SimpleTransformSequence;

/**
 * A257679 The smallest nonzero digit present in the factorial base representation (A007623) of n, 0 if no nonzero digits present.
 * digits present.
 * @author Gregory Morse
 */
public class A257679 extends SimpleTransformSequence {

  /** Construct the sequence. */
  public A257679() {
    super(0, new A001477(), n -> ZUtils.factorialBaseList(n).stream().filter(d -> !d.isZero()).min(Z::compareTo).orElse(Z.ZERO));
  }
}
