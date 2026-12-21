package irvine.oeis.a193;

import irvine.math.function.Functions;
import irvine.math.z.Z;
import irvine.oeis.a100.A100995;
import irvine.oeis.transform.SimpleTransformSequence;

/**
 * A193056 Reciprocals are the complement to logarithm of Riemann zeta. a(1)=0, for n&gt;1: a(n) = A008683(n) + A100995(n).
 * @author Gregory Morse
 */
public class A193056 extends SimpleTransformSequence {

  /** Construct the sequence. */
  public A193056() {
    super(1, new A100995(), (n, v) -> n == 1 ? Z.ZERO : v.add(Functions.MOBIUS.z(n)));
  }
}
