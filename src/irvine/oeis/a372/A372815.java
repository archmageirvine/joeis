package irvine.oeis.a372;

import irvine.math.z.Z;
import irvine.oeis.a364.A364391;
import irvine.oeis.transform.SimpleTransformSequence;

/**
 * A372815 The square of n minus (the largest divisor d of n with 2 &lt;= d &lt;= m-1, or 0 if there is no such divisor).
 * @author Gregory Morse
 */
public class A372815 extends SimpleTransformSequence {

  /** Construct the sequence. */
  public A372815() {
    super(1, new A364391(), (n, t) -> Z.valueOf(n).square().subtract(n).add(t));
  }
}
