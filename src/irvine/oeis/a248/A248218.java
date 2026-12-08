package irvine.oeis.a248;

import irvine.math.z.Z;
import irvine.oeis.LambdaSequence;

/**
 * A248218 Period in residues modulo n in iteration of x^2 + 1 starting at 0.
 * @author Gregory Morse
 */
public class A248218 extends LambdaSequence {

  /** Construct the sequence. */
  public A248218() {
    super(1, A248218::period);
  }
  private static long step(final long x, final long n) {
    return (x * x + 1) % n;
  }

  private static Z period(final long n) {
    if (n <= Integer.MAX_VALUE) {
      // Brent's algorithm, with one modular squaring per step.
      long power = 1;
      long length = 1;
      long slow = 0;
      long fast = step(0, n);
      while (slow != fast) {
        if (power == length) {
          slow = fast;
          power *= 2;
          length = 0;
        }
        fast = step(fast, n);
        ++length;
      }
      return Z.valueOf(length);
    }
    final Z modulus = Z.valueOf(n);
    long power = 1;
    long length = 1;
    Z slow = Z.ZERO;
    Z fast = Z.ONE;
    while (!slow.equals(fast)) {
      if (power == length) {
        slow = fast;
        power *= 2;
        length = 0;
      }
      fast = fast.square().add(1).mod(modulus);
      ++length;
    }
    return Z.valueOf(length);
  }

}
