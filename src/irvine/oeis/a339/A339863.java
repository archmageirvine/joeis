package irvine.oeis.a339;

import irvine.math.z.Z;
import irvine.oeis.Sequence1;
import irvine.oeis.a328.A328897;

/**
 * A339863 Odd numbers k &gt; 1 such that A005179(k-1) &gt; A005179(k) &lt; A005179(k+1) &gt; A005179(k+2) &lt; A005179(k+3).
 * @author Gregory Morse
 */
public class A339863 extends Sequence1 {

  private final A328897 mSeq = new A328897();
  private Z mNext = mSeq.next();

  @Override
  public Z next() {
    Z prev;
    do {
      prev = mNext;
      mNext = mSeq.next();
    } while (!prev.add(2).equals(mNext));
    return prev;
  }
}
