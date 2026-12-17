package irvine.oeis.a120;

import irvine.math.z.Z;
import irvine.oeis.FiniteSequence;

/**
 * A120822 a(n) consecutive digits ascending beginning with the digit 4 give a prime.
 * @author Georg Fischer
 */
public class A120822 extends FiniteSequence {

  protected A120822(final int first) {
    super(1, BRIEF, new Z[0]);
    Z prefix = Z.ZERO;
    int digit = first;
    for (int n = 1; size() < 3; ++n) {
      prefix = prefix.multiply(10).add(digit);
      if (prefix.bigIntegerValue().isProbablePrime(100)) {
        add(Z.valueOf(n));
      }
      digit = (digit + 1) % 10;
    }
  }

  /** Construct the sequence. */
  public A120822() {
    this(4);
  }
}
