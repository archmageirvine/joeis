package irvine.oeis.a221;

import irvine.math.z.Z;
import irvine.oeis.Sequence1;
import irvine.oeis.a006.A006577;
import irvine.oeis.a222.A222118;

/**
 * A221956 Number of values in the Collatz (3x+1) trajectory starting at n that are also present in the trajectory for some k &lt; n.
 * @author Gregory Morse
 */
public class A221956 extends Sequence1 {

  private final A006577 mLength = new A006577();
  private final A222118 mNew = new A222118();

  @Override
  public Z next() {
    return mLength.next().add(1).subtract(mNew.next());
  }
}
