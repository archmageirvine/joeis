package irvine.oeis.a230;

import irvine.math.z.Z;
import irvine.oeis.Sequence1;
import irvine.oeis.a084.A084558;
import irvine.oeis.a219.A219666;

/**
 * A230411 a(n) = minimal k for which A219665(k) &gt;= n; a(n) = one more than the factorial base width (A084558) of the (n-1)th term in the infinite trunk of factorial beanstalk (A219666).
 * @author Gregory Morse
 */
public class A230411 extends Sequence1 {

  private final A219666 mTrunk = new A219666();
  private final A084558 mWidth = new A084558();

  @Override
  public Z next() {
    return mWidth.a(mTrunk.next()).add(1);
  }
}
