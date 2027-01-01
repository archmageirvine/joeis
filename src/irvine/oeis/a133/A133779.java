package irvine.oeis.a133;

import java.util.Arrays;

import irvine.factor.factor.Jaguar;
import irvine.math.z.Z;
import irvine.oeis.a131.A131038;
import irvine.oeis.triangle.DivisorRows;

/**
 * A133779 Irregular array: n-th row lists the "isolated divisors" of n. A positive divisor k of n is isolated if neither k-1 nor k+1 divides n.
 * @author Gregory Morse
 */
public class A133779 extends DivisorRows {

  /** Construct the sequence. */
  public A133779() {
    super(1, 1, n -> n == 2 ? new Z[] {Z.ZERO} : Arrays.stream(Jaguar.factor(n).divisorsSorted())
      .filter(d -> A131038.isIsolated(n, d.longValue())).toArray(Z[]::new));
  }
}
