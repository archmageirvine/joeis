package irvine.oeis.a232;

import irvine.math.z.Z;
import irvine.math.z.ZUtils;
import irvine.oeis.a000.A000217;
import irvine.oeis.transform.SimpleTransformSequence;

/**
 * A232094 a(n) = A060130(A000217(n)); number of nonzero digits in factorial base representation (A007623) of 0+1+2+...+n.
 * @author Gregory Morse
 */
public class A232094 extends SimpleTransformSequence {

  /** Construct the sequence. */
  public A232094() {
    super(new A000217(), n -> Z.valueOf(ZUtils.factorialBaseList(n).stream().filter(d -> !d.isZero()).count()));
  }
}
