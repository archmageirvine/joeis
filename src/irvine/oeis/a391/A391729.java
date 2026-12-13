package irvine.oeis.a391;

import irvine.math.z.Z;
import irvine.oeis.LambdaSequence;
import irvine.oeis.a065.A065621;

/**
 * A391729 a(n) = Sum_{k=1..A003817(n)} [A048720(A065621(n),k) == n*k], where [ ] is the Iverson bracket.
 * @author Gregory Morse
 */
public class A391729 extends LambdaSequence {

  private static final A065621 MULTIPLIERS = new A065621();

  private static long count(final long a, final long b, final int bits, final long carry, final long tail) {
    if (bits == 0) {
      return carry == tail ? 1 : 0;
    }
    // At the next bit the input contributes the same parity to both
    // products. A mismatch in the accumulated tails excludes both choices.
    if (((carry ^ tail) & 1) != 0) {
      return 0;
    }
    return count(a, b, bits - 1, carry >>> 1, tail >>> 1)
      + count(a, b, bits - 1, (carry + a) >>> 1, (tail ^ b) >>> 1);
  }

  private static Z count(final Z a, final Z b, final int bits, final Z carry, final Z tail) {
    if (bits == 0) {
      return carry.equals(tail) ? Z.ONE : Z.ZERO;
    }
    if (carry.isOdd() != tail.isOdd()) {
      return Z.ZERO;
    }
    return count(a, b, bits - 1, carry.divide2(), tail.divide2())
      .add(count(a, b, bits - 1, carry.add(a).divide2(), tail.xor(b).divide2()));
  }

  private static Z count(final long index) {
    final long odd = index >>> Long.numberOfTrailingZeros(index);
    final int bits = Long.SIZE - Long.numberOfLeadingZeros(index);
    if (odd == 1) {
      return A391588.ones(index);
    }
    final Z a = Z.valueOf(odd);
    final Z b = MULTIPLIERS.a(a);
    if (bits < Long.SIZE - 1) {
      return Z.valueOf(count(odd, b.longValueExact(), bits, 0, 0) - 1);
    }
    return count(a, b, bits, Z.ZERO, Z.ZERO).subtract(1);
  }

  /** Construct the sequence. */
  public A391729() {
    super(1, A391729::count);
  }
}
