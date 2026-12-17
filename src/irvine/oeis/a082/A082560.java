package irvine.oeis.a082;

import irvine.math.z.Z;
import irvine.oeis.CachedSequence;

/**
 * A082560 a(1)=1, a(n)=2*a(n-1) if n is odd, or a(n)=a(n/2)+1 if n is even.
 * @author Georg Fischer, Gregory Morse
 */
public class A082560 extends CachedSequence {

  protected A082560(final int base) {
    super(1, Long.class, (self, n) -> n == 1 ? Z.ONE : n % base == 0 ? self.a(n / base).add(1) : self.a(n - 1).multiply(base));
  }

  /** Construct the sequence. */
  public A082560() {
    this(2);
  }
}
