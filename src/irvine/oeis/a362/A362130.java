package irvine.oeis.a362;

import irvine.math.z.Z;
import irvine.oeis.a360.A360179;
import irvine.oeis.transform.SimpleTransformSequence;

/**
 * A362130 a(n) = A000005(A360179(n)) mod 2.
 * @author Gregory Morse
 */
public class A362130 extends SimpleTransformSequence {

  /** Construct the sequence. */
  public A362130() {
    super(1, new A360179(), t -> t.isSquare() ? Z.ONE : Z.ZERO);
  }
}
