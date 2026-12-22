package irvine.oeis.a403;

import irvine.math.z.Binomial;
import irvine.math.z.Integers;
import irvine.math.z.Z;
import irvine.oeis.CachedSequence;
import irvine.oeis.DirectSequence;
import irvine.oeis.a000.A000364;

/**
 * A403178 Number of partitions of [n] into lists of length 1 or even length, with each list of even length alternating and starting with a descent.
 * @author Gregory Morse
 */
public class A403178 extends CachedSequence {

  /** Construct the sequence. */
  public A403178() {
    this(1);
  }

  protected A403178(final int orientations) {
    this(orientations, DirectSequence.forceCreate(0, new A000364()));
  }

  private A403178(final int orientations, final DirectSequence secant) {
    super(0, Long.class, (self, n) -> n == 0 ? Z.ONE : self.a(n - 1)
      .add(Integers.SINGLETON.sum(1, n / 2, j -> Binomial.binomial(n - 1, 2 * j - 1)
        .multiply(secant.a(j)).multiply(self.a(n - 2 * j))).multiply(orientations)));
  }
}
