package irvine.oeis.a157;

import irvine.math.function.Functions;
import irvine.math.z.Z;
import irvine.oeis.Combiner;
import irvine.oeis.a051.A051903;
import irvine.oeis.a051.A051904;

/**
 * A157754 a(1) = 0, a(n) = lcm(A051904(n), A051903(n)) for n &gt;= 2.
 * @author Gregory Morse
 */
public class A157754 extends Combiner {

  /** Construct the sequence. */
  public A157754() {
    super(1, new A051904(), new A051903(), (a, b) -> a.isZero() ? Z.ZERO : Functions.LCM.z(a, b));
  }
}
