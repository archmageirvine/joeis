package irvine.oeis.a164;

import irvine.math.z.Z;
import irvine.oeis.Sequence2;
import irvine.oeis.a120.A120070;
import irvine.oeis.a120.A120072;

/**
 * A164561 Triangle with elements A120070(m,n)/A120072(m,n) read by rows, m&gt;=2, 1&lt;=n&lt;m.
 * @author Gregory Morse
 */
public class A164561 extends Sequence2 {

  private final A120070 mA = new A120070();
  private final A120072 mB = new A120072();

  @Override
  public Z next() {
    return mA.next().divide(mB.next());
  }
}
