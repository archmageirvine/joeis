package irvine.oeis.a333;

import irvine.math.z.Z;
import irvine.oeis.Sequence1;
import irvine.oeis.a014.A014197;
import irvine.oeis.a307.A307853;

/**
 * A333820 a(n) is the number of pairs (q,r) such that q &lt;= r and phi(q) + phi(r) = 2*n.
 * @author Gregory Morse
 */
public class A333820 extends Sequence1 {

  private final A307853 mOrdered = new A307853();
  private final A014197 mDiagonal = new A014197();

  @Override
  public Z next() {
    mOrdered.next();
    return mOrdered.next().add(mDiagonal.next()).divide2();
  }
}
