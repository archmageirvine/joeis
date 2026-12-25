package irvine.oeis.a373;

import java.util.List;

import irvine.math.z.Z;
import irvine.oeis.LambdaSequence;
import irvine.oeis.transform.PrimorialDigits;

/**
 * A373606 Sum of the even-indexed digits in the primorial base representation (A049345) of n.
 * @author Gregory Morse
 */
public class A373606 extends LambdaSequence {

  /** Construct the sequence. */
  public A373606() {
    super(0, n -> sum(n, 0));
  }

  static Z sum(final long n, final int parity) {
    final List<Z> d = PrimorialDigits.digits(Z.valueOf(n));
    Z sum = Z.ZERO;
    for (int j = d.size() - 1 - parity; j >= 0; j -= 2) {
      sum = sum.add(d.get(j));
    }
    return sum;
  }
}
