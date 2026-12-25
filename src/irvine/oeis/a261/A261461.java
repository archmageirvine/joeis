package irvine.oeis.a261;

import java.util.Set;

import irvine.math.BinarySubwords;
import irvine.math.z.Z;
import irvine.oeis.LambdaSequence;

/**
 * A261461 a(n) is the smallest nonzero number that is not a substring of n in its binary representation.
 * @author Gregory Morse
 */
public class A261461 extends LambdaSequence {

  /** Construct the sequence. */
  public A261461() {
    super(0, A261461::compute);
  }

  private static Z compute(final long n) {
    final Set<Z> values = BinarySubwords.values(Long.toBinaryString(n));
    Z k = Z.ONE;
    while (values.contains(k)) {
      k = k.add(1);
    }
    return k;
  }
}
