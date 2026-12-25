package irvine.oeis.a179;

import irvine.math.z.Z;
import irvine.oeis.transform.SimpleTransformSequence;

/**
 * A179421 E.g.f. A(x) satisfies: x*A(x) equals column 0 in the matrix log of the Riordan array (A(x), x*A(x)).
 * @author Gregory Morse
 */
public class A179421 extends SimpleTransformSequence {

  /** Construct the sequence. */
  public A179421() {
    super(0, new A179420().skip(1), (n, v) -> v.divide(Z.valueOf(n).add(1)));
  }
}
