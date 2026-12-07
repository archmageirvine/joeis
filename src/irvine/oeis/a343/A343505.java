package irvine.oeis.a343;

import irvine.math.z.FactorialFractions;
import irvine.math.z.Z;
import irvine.oeis.a001.A001477;
import irvine.oeis.transform.SimpleTransformSequence;

/**
 * A343505 a(n) is the least common multiple of the nonzero digits in factorial base expansion of 1/n.
 * @author Gregory Morse
 */
public class A343505 extends SimpleTransformSequence {

  /** Construct the sequence. */
  public A343505() {
    super(1, new A001477().skip(1), n -> FactorialFractions.reciprocalDigits(n).stream().filter(d -> !d.isZero()).reduce(Z.ONE, (a, d) -> a.divide(a.gcd(d)).multiply(d)));
  }
}
