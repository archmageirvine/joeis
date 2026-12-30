package irvine.oeis.a304;

import irvine.math.z.Z;
import irvine.oeis.LambdaSequence;

/**
 * A304036 Number of partitions of n into at most 2 copies of 1!, 3 copies of 2!, 4 copies of 3!, ... .
 * @author Gregory Morse
 */
public class A304036 extends LambdaSequence {

  private static Z count(final long n, final long radix) {
    if (n < radix) {
      return Z.ONE;
    }
    // A zero digit can also be represented by carrying one unit down.
    final Z t = count(n / radix, radix + 1);
    return n % radix == 0 ? t.add(count(n / radix - 1, radix + 1)) : t;
  }

  /** Construct the sequence. */
  public A304036() {
    super(0, n -> count(n, 2));
  }
}
