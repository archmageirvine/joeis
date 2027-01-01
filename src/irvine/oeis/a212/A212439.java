package irvine.oeis.a212;

import irvine.math.z.Z;
import irvine.oeis.a181.A181935;
import irvine.oeis.transform.SimpleTransformSequence;

/**
 * A212439 a(n) = 2*n + A181935(n) mod 2.
 * @author Gregory Morse
 */
public class A212439 extends SimpleTransformSequence {

  /** Construct the sequence. */
  public A212439() {
    super(0, new A181935(), (k, n) -> Z.valueOf(k).multiply2().add(n.mod(2)));
  }
}
