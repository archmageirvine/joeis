package irvine.oeis.a193;

import irvine.math.z.Z;
import irvine.oeis.transform.SimpleTransformSequence;

/**
 * A193265 E.g.f. A(x) = G(x)/x where G(x) satisfies: G(G(G(x))) = 2*x*G'(x) - G(x).
 * @author Gregory Morse
 */
public class A193265 extends SimpleTransformSequence {

  /** Construct the sequence. */
  public A193265() {
    super(0, new A193264(), (n, v) -> v.divide(Z.valueOf(n).add(1)));
  }
}
