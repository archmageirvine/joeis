package irvine.oeis.a323;

import irvine.math.z.Z;
import irvine.oeis.gf.DiagonalPowerSequence;

/**
 * A323693 G.f. A(x) satisfies: [x^n] A(x)^(n+1) = (n+1)^2 * [x^(n-1)] A(x)^(n+1) for n &gt;= 1 with A'(0) = 2.
 * @author Gregory Morse
 */
public class A323693 extends DiagonalPowerSequence {

  /** Construct the sequence. */
  public A323693() {
    super(false, 2, n -> n.add(1), n -> Z.ZERO, n -> n.add(1).square());
  }
}
