package irvine.oeis.a088;

import irvine.math.z.Z;
import irvine.oeis.DirectSequence;
import irvine.oeis.LambdaSequence;
import irvine.oeis.a050.A050291;

/**
 * A088808 Number of subsets of {1, ..., n} that are not double-free.
 * @author Gregory Morse
 */
public class A088808 extends LambdaSequence {

  /** Construct the sequence. */
  public A088808() {
    this(DirectSequence.create(new A050291()));
  }

  private A088808(final DirectSequence a050291) {
    super(0, n ->
      Z.valueOf(n).equals(Z.ZERO) ? Z.ZERO : Z.ONE.shiftLeft(n).subtract(a050291.a(Z.valueOf(n))));
  }
}
