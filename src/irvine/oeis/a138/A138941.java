package irvine.oeis.a138;

import irvine.math.z.Z;
import irvine.oeis.a128.A128028;
import irvine.oeis.transform.SimpleTransformSequence;

/**
 * A138941 Primes of the form (13^k - 3^k)/10.
 * @author Georg Fischer
 */
public class A138941 extends SimpleTransformSequence {

  /** Construct the sequence. */
  public A138941() {
    super(new A128028(), k -> Z.valueOf(13).pow(k.longValueExact()).subtract(Z.valueOf(3).pow(k.longValueExact())).divide(10));
  }
}
