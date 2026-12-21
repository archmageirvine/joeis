package irvine.oeis.a302;

import irvine.math.z.Z;
import irvine.oeis.LambdaSequence;
import irvine.oeis.gf.NestedPowerSeries;

/**
 * A302686 a(n) = [x^n] 1 + x*(1 + x*(1 + x*(1 + x*(1 + ...)^(4*n))^(3*n))^(2*n))^n.
 * @author Gregory Morse
 */
public class A302686 extends LambdaSequence {

  /** Construct the sequence. */
  public A302686() {
    super(0, n -> new NestedPowerSeries(0, k -> Z.valueOf(n).multiply(k)).skip(Math.toIntExact(n)).next());
  }
}
