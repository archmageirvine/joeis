package irvine.oeis.a274;

import irvine.math.z.Z;
import irvine.oeis.triangle.DivisorRows;

/**
 * A274658 Irregular triangle which lists in row n the divisors of 2*n+1.
 * @author Gregory Morse
 */
public class A274658 extends DivisorRows {

  /** Construct the sequence. */
  public A274658() {
    super(0, 0, n -> divisors(Z.valueOf(n).multiply2().add(1)));
  }
}
