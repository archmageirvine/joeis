package irvine.oeis.a165;

import irvine.math.z.Z;
import irvine.oeis.Sequence1;
import irvine.oeis.a094.A094310;
import irvine.oeis.a120.A120070;

/**
 * A165969 Triangle read by rows: T(n,m) = A094310(n,m)*A120070(n+1,m), 1 &lt;= m &lt;= n.
 * @author Gregory Morse
 */
public class A165969 extends Sequence1 {

  private final A094310 mA = new A094310();
  private final A120070 mB = new A120070();

  @Override
  public Z next() {
    return mA.next().multiply(mB.next());
  }
}
