package irvine.oeis.a302;

import irvine.math.z.Z;
import irvine.oeis.LambdaSequence;
import irvine.oeis.gf.NestedPowerSeries;

/**
 * A302657 a(n) = [x^n] 1 + x*(1 + 2*x*(1 + 3*x*(1 + 4*x*(1 + 5*x*(1 + ...)^n)^n)^n)^n)^n.
 * @author Gregory Morse
 */
public class A302657 extends LambdaSequence {

  /** Construct the sequence. */
  public A302657() {
    super(0, n -> new NestedPowerSeries(0, k -> Z.valueOf(n), k -> k + 1).skip(Math.toIntExact(n)).next());
  }
}
