package irvine.oeis.a303;

import irvine.math.z.Z;
import irvine.oeis.DirectSequence;
import irvine.oeis.Sequence0;
import irvine.oeis.a206.A206913;

/**
 * A303536 Number of terms in greedy partition of n into binary palindromes.
 * @author Gregory Morse
 */
public class A303536 extends Sequence0 {

  private final DirectSequence mFloor = new A206913();
  private long mN = -1;

  @Override
  public Z next() {
    long v = ++mN;
    int count = 0;
    while (v != 0) {
      v -= mFloor.a(v).longValueExact();
      ++count;
    }
    return Z.valueOf(count);
  }
}
