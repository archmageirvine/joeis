package irvine.oeis.a158;

import irvine.math.z.Z;
import irvine.oeis.a003.A003418;
import irvine.oeis.transform.SimpleTransformSequence;

/**
 * A158851 a(n) = lcm(1,2,3,...,n) mod (n+1).
 * @author Gregory Morse
 */
public class A158851 extends SimpleTransformSequence {

  /** Construct the sequence. */
  public A158851() {
    super(1, new A003418().skip(1), (n, v) -> v.mod(Z.valueOf(n + 1L)));
  }
}
