package irvine.oeis.a327;

import irvine.math.function.Functions;
import irvine.math.z.Z;
import irvine.oeis.transform.SimpleTransformSequence;

/**
 * A327964 a(1) = 1, and for n &gt; 1, a(n) = A276085(A327963(n)).
 * @author Gregory Morse
 */
public class A327964 extends SimpleTransformSequence {

  /** Construct the sequence. */
  public A327964() {
    super(1, new A327963(), d -> d.isZero() ? Z.ONE : Functions.PRIMORIAL_BASE_LOG.z(d));
  }
}
