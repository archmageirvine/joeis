package irvine.oeis.a343;

import irvine.math.z.Z;
import irvine.math.z.ZUtils;
import irvine.oeis.a001.A001477;
import irvine.oeis.transform.SimpleTransformSequence;

/**
 * A343504 a(n) is the least common multiple of the nonzero digits in factorial base expansion of n.
 * @author Gregory Morse
 */
public class A343504 extends SimpleTransformSequence {

  /** Construct the sequence. */
  public A343504() {
    super(0, new A001477(), n -> ZUtils.factorialBaseList(n).stream().filter(d -> !d.isZero()).reduce(Z.ONE, (a, d) -> a.divide(a.gcd(d)).multiply(d)));
  }
}
