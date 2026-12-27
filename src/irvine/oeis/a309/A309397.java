package irvine.oeis.a309;

import irvine.math.function.Functions;
import irvine.math.z.Z;
import irvine.oeis.a001.A001008;
import irvine.oeis.transform.SimpleTransformSequence;

/**
 * A309397 a(n) = gcd(n^2, A001008(n-1)) for n &gt; 1.
 * @author Gregory Morse
 */
public class A309397 extends SimpleTransformSequence {

  /** Construct the sequence. */
  public A309397() {
    super(2, new A001008(), (n, v) -> Functions.GCD.z(Z.valueOf(n).square(), v));
  }
}
