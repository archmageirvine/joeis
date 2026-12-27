package irvine.oeis.a000;

import irvine.math.z.Z;
import irvine.oeis.ComplementSequence;
import irvine.oeis.Sequence1;
import irvine.oeis.a027.A027868;

/**
 * A000966 n! never ends in this many 0's.
 * @author Sean A. Irvine
 */
public class A000966 extends Sequence1 {

  private final ComplementSequence mComplement = new ComplementSequence(new A027868());

  @Override
  public Z next() {
    return mComplement.next();
  }
}
