package irvine.oeis.a219;

import irvine.math.z.Z;
import irvine.oeis.Sequence2;

/**
 * A219095 Numbers k such that if b/c &gt; 1 is the least reduced fraction using divisors b and c of k, then c &gt; 1.
 * @author Gregory Morse
 */
public class A219095 extends Sequence2 {

  private final A219093 mSeq = new A219093();
  private long mN = 1;

  @Override
  public Z next() {
    do {
      ++mN;
    } while (Z.ONE.equals(mSeq.next()));
    return Z.valueOf(mN);
  }
}
