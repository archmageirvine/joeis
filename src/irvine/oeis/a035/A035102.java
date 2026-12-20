package irvine.oeis.a035;

import irvine.math.z.Z;
import irvine.oeis.Sequence2;
import irvine.oeis.Sequence;
import irvine.oeis.a000.A000108;

/**
 * A035102 Composite binary rooted trees with external nodes.
 * @author Sean A. Irvine
 */
public class A035102 extends Sequence2 {

  private final A035010 mSource = new A035010();

  private final Sequence mCatalan = new A000108().skip(1);

  @Override
  public Z next() {
    return mCatalan.next().subtract(mSource.next());
  }
}
