package irvine.oeis.a090;

import irvine.math.z.Z;
import irvine.oeis.Sequence;
import irvine.oeis.Sequence1;
import irvine.oeis.a141.A141468;

/**
 * A090821 Numbers that are products of two consecutive nonprimes.
 * @author Gregory Morse
 */
public class A090821 extends Sequence1 {

  private final Sequence mNonprimes = new A141468().skip(1);
  private Z mPrevious = mNonprimes.next();

  @Override
  public Z next() {
    final Z next = mNonprimes.next();
    final Z product = mPrevious.multiply(next);
    mPrevious = next;
    return product;
  }
}
