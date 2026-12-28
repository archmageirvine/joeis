package irvine.oeis.a210;

import irvine.math.z.Z;
import irvine.oeis.a209.A209631;

/**
 * A210638 Iterated R\u00e9nyi numbers. Square array A(n,k), n&gt;=0, k&gt;=0, read by antidiagonals, A(n,k) = exponential transform applied n times to the constant function -1, evaluated at k.
 * @author Gregory Morse
 */
public class A210638 extends A209631 {

  @Override
  protected Z initial(final int k) {
    return Z.NEG_ONE;
  }
}
