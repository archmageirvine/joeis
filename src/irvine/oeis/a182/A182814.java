package irvine.oeis.a182;

import irvine.math.z.Z;
import irvine.oeis.Sequence0;
import irvine.oeis.a002.A002024;
import irvine.oeis.a002.A002262;

/**
 * A182814 Main diagonal of table A182630.
 * @author Gregory Morse
 */
public class A182814 extends Sequence0 {

  private final A002024 mMultiplier = new A002024();
  private final A002262 mIntercept = new A002262();
  private long mN = -1;

  @Override
  public Z next() {
    return mMultiplier.next().multiply(++mN).add(mIntercept.next());
  }

  /** Construct the sequence. */
  public A182814() {
    super();
  }
}
