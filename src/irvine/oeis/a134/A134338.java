package irvine.oeis.a134;

import irvine.math.z.Z;
import irvine.oeis.a131.A131038;
import irvine.oeis.transform.DivisorFoldSequence;

/**
 * A134338 a(n) = product of the "isolated divisors" of n. A divisor k of n is isolated if neither k-1 nor k+1 divides n.
 * @author Gregory Morse
 */
public class A134338 extends DivisorFoldSequence {

  /** Construct the sequence. */
  public A134338() {
    super(1, Z.ONE, Z::multiply, (n, d) -> A131038.isIsolated(n.longValueExact(), d.longValueExact()) ? d : Z.ONE);
  }
}
