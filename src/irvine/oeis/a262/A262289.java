package irvine.oeis.a262;

import java.util.Set;

import irvine.math.BinarySubwords;
import irvine.math.z.Z;
import irvine.oeis.LambdaSequence;

/**
 * A262289 a(n) = smallest positive number, not a power of 2, that is not a substring of n in its binary representation.
 * @author Gregory Morse
 */
public class A262289 extends LambdaSequence {

  /** Construct the sequence. */
  public A262289() {
    super(0, A262289::compute);
  }

  private static Z compute(final long n) {
    final Set<Z> values = BinarySubwords.values(Long.toBinaryString(n));
    Z k = Z.ONE;
    while (values.contains(k) || k.bitCount() == 1) {
      k = k.add(1);
    }
    return k;
  }
}
