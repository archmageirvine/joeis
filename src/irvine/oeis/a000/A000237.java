package irvine.oeis.a000;

import java.util.ArrayList;

import irvine.math.z.Z;
import irvine.oeis.Sequence;
import irvine.oeis.Sequence0;
import irvine.oeis.Sequence1;
import irvine.oeis.transform.BikTransformSequence;
import irvine.oeis.transform.EulerTransform;

/**
 * A000237 Number of mixed Husimi trees with n nodes; or rooted polygonal cacti with bridges.
 * @author Sean A. Irvine
 */
public class A000237 extends Sequence0 {

  // Thanks to Christian Bower for helping me get this working.

  protected final ArrayList<Z> mA = new ArrayList<>();

  private final Sequence mTransform = new EulerTransform(new BikTransformSequence(0, new Sequence1() {
    @Override
    public Z next() {
      return mA.get(mA.size() - 1);
    }
  }, 0).skip(1), 1);

  @Override
  public Z next() {
    final Z term = mA.isEmpty() ? Z.ZERO : mTransform.next();
    mA.add(term);
    return term;
  }
}
