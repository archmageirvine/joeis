package irvine.oeis.a163;

import irvine.math.z.Z;
import irvine.oeis.a058.A058015;
import irvine.oeis.transform.SimpleTransformSequence;

/**
 * A163320 Primes of the form 2^k + k^3.
 * @author Georg Fischer
 */
public class A163320 extends SimpleTransformSequence {

  /** Construct the sequence. */
  public A163320() {
    super(new A058015(), k -> Z.ONE.shiftLeft(k.intValueExact()).add(k.pow(3)));
  }
}
