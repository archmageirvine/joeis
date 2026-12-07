package irvine.oeis.a275;

import irvine.math.z.Z;
import irvine.math.z.ZUtils;
import irvine.oeis.a001.A001477;
import irvine.oeis.transform.SimpleTransformSequence;

/**
 * A275736 a(n) has base-2 representation with ones in those digit-positions where n contains ones in its factorial base representation, and zeros in all the other positions.
 * base representation, and zeros in all the other positions.
 * @author Gregory Morse
 */
public class A275736 extends SimpleTransformSequence {

  /** Construct the sequence. */
  public A275736() {
    super(0, new A001477(), n -> ZUtils.factorialBaseList(n).stream().reduce(Z.ZERO, (a, d) -> a.multiply2().add(Z.ONE.equals(d) ? Z.ONE : Z.ZERO)));
  }
}
