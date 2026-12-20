package irvine.oeis.a181;

import irvine.math.z.Z;
import irvine.oeis.DirectSequence;
import irvine.oeis.LambdaSequence;

/**
 * A181490 Numbers k such that 3*2^k-1 and 3*2^k+1 are twin primes (A001097).
 * @author Georg Fischer
 */
public class A181490 extends LambdaSequence {

  private A181490(final DirectSequence seq) {
    super(1, n -> Z.valueOf(seq.a(n).getLowestSetBit()));
  }

  /** Construct the sequence. */
  public A181490() {
    this(DirectSequence.create(new A181493()));
  }
}
