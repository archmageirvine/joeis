package irvine.oeis.a305;

import irvine.math.z.Z;
import irvine.oeis.DirectSequence;
import irvine.oeis.LambdaSequence;
import irvine.oeis.a302.A302777;
import irvine.oeis.a302.A302778;

/**
 * A305979 Filter sequence for a(Fermi-Dirac primes) = constant sequences.
 * @author Gregory Morse
 */
public class A305979 extends LambdaSequence {

  /** Construct the sequence. */
  public A305979() {
    this(DirectSequence.forceCreate(1, new A302777()), DirectSequence.forceCreate(1, new A302778()));
  }

  private A305979(final DirectSequence a302777, final DirectSequence a302778) {
    super(1, n ->
      Z.ONE.equals(Z.valueOf(n)) ? Z.valueOf(n) : (Z.ONE.equals(a302777.a(Z.valueOf(n))) ? Z.TWO : Z.ONE
        .add(n).subtract(a302778.a(Z.valueOf(n)))));
  }
}
