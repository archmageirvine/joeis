package irvine.oeis.a210;

import irvine.math.z.Z;
import irvine.oeis.a194.A194446;
import irvine.oeis.transform.SimpleTransformSequence;

/**
 * A210451 n minus the number of parts in the n-th region of the set of partitions of j, if 1&lt;=n&lt;=A000041(j), with a(0) = 0.
 * @author Gregory Morse
 */
public class A210451 extends SimpleTransformSequence {

  /** Construct the sequence. */
  public A210451() {
    super(0, new A194446().prepend(0), (n, v) -> Z.valueOf(n).subtract(v));
  }
}
