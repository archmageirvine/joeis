package irvine.oeis.a114;

import java.util.BitSet;

import irvine.math.function.Functions;
import irvine.math.z.Z;
import irvine.oeis.FiniteSequence;

/**
 * A114029 Rearrangement of Fibonacci numbers so that the n-th partial concatenation is a multiple of the n-th Fibonacci number.
 * @author Georg Fischer
 * @author Gregory Morse
 */
public class A114029 extends FiniteSequence {

  /**
   * Construct the sequence.
   * @param quotient return partial concatenation divided by Fibonacci(n)
   */
  protected A114029(final boolean quotient) {
    super(1, FINITE, new Z[0]);
    final BitSet used = new BitSet();
    Z prefix = Z.ZERO;
    // At n = 10 the prefix is +/-1 mod 11. The appended Fibonacci
    // number must be divisible by 5, but such numbers are 0 or +/-5
    // mod 11 (inspect one period of length 20 modulo 55).
    for (int n = 1; n < 10; ++n) {
      final Z divisor = Functions.FIBONACCI.z(n);
      for (int k = used.nextClearBit(1); ; k = used.nextClearBit(k + 1)) {
        final Z f = Functions.FIBONACCI.z(k);
        final Z value = new Z(prefix.toString() + f);
        if (value.mod(divisor).isZero()) {
          add(quotient ? value.divide(divisor) : f);
          used.set(k);
          prefix = value;
          break;
        }
      }
    }
  }

  /** Construct the sequence. */
  public A114029() {
    this(false);
  }
}
