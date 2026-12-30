package irvine.oeis.a212;

import irvine.math.function.Functions;
import irvine.math.z.Z;
import irvine.oeis.a211.A211225;

/**
 * A212663 Number of ways to represent n' as x' + y', where x+y = n, y &gt;= x &gt; 0, and n', x', y' are the arithmetic derivatives of n, x, y.
 * @author Gregory Morse
 */
public class A212663 extends A211225 {

  @Override
  protected Z value(final int n) {
    return Functions.ARD.z(n);
  }
}
