package irvine.oeis.a262;

import irvine.math.function.Functions;
import irvine.oeis.transform.SimpleTransformSequence;

/**
 * A262510 Parent nodes of nonzero terms of A262509: a(n) = A049820(A262509(n)).
 * @author Gregory Morse
 */
public class A262510 extends SimpleTransformSequence {

  /** Construct the sequence. */
  public A262510() {
    super(1, new A262509().skip(1), (n, v) -> v.subtract(Functions.SIGMA0.z(v)));
  }
}
