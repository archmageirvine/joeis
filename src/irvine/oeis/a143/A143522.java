package irvine.oeis.a143;

import irvine.math.series.Series;
import irvine.math.z.Z;
import irvine.oeis.LambdaSequence;
import irvine.oeis.gf.EgfSequence;

/**
 * A143522 a(n) = n-fold Dumont operator of x evaluated at x=1, y=1, z=2.
 * @author Gregory Morse
 */
public class A143522 extends EgfSequence {

  /** Construct the sequence. */
  public A143522() {
    super(0, SQ.divide(SQ.one(), Series.createEgf(
      new LambdaSequence(n -> Z.THREE.pow(n / 2).multiply((n & 1) == 0 ? 1 : -2)))));
  }
}
