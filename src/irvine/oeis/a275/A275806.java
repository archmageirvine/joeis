package irvine.oeis.a275;

import irvine.math.z.Z;
import irvine.math.z.ZUtils;
import irvine.oeis.a001.A001477;
import irvine.oeis.transform.SimpleTransformSequence;

/**
 * A275806 a(n) = number of distinct nonzero digits in factorial base representation of n.
 * @author Gregory Morse
 */
public class A275806 extends SimpleTransformSequence {

  /** Construct the sequence. */
  public A275806() {
    super(0, new A001477(), n -> Z.valueOf(ZUtils.factorialBaseList(n).stream().filter(d -> !d.isZero()).distinct().count()));
  }
}
