package irvine.oeis.a261;

import java.util.Set;

import irvine.math.BinarySubwords;
import irvine.math.z.Z;
import irvine.oeis.LambdaSequence;

/**
 * A261922 a(n) = smallest nonnegative number that is not a substring of n in its binary representation.
 * @author Gregory Morse
 */
public class A261922 extends LambdaSequence {

  /** Construct the sequence. */
  public A261922() {
    super(0, A261922::compute);
  }

  private static Z compute(final long n) {
    final Set<Z> values = BinarySubwords.values(Long.toBinaryString(n));
    Z k = Z.ZERO;
    while (values.contains(k)) {
      k = k.add(1);
    }
    return k;
  }
}
