package irvine.oeis.a138;

import irvine.math.z.Z;
import irvine.oeis.a128.A128336;
import irvine.oeis.transform.SimpleTransformSequence;

/**
 * A138958 Primes of the form (6^k + 5^k)/11.
 * @author Georg Fischer
 */
public class A138958 extends SimpleTransformSequence {

  /** Construct the sequence. */
  public A138958() {
    super(new A128336(), k -> Z.valueOf(6).pow(k.longValueExact()).add(Z.valueOf(5).pow(k.longValueExact())).divide(11));
  }
}
