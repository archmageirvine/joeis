package irvine.oeis.a247;

import irvine.math.z.Z;
import irvine.oeis.Combiner;
import irvine.oeis.FilterPositionSequence;
import irvine.oeis.a034.A034448;
import irvine.oeis.a188.A188999;

/**
 * A247825 Numbers which are the difference between the sum of their bi-unitary divisors and the sum of their unitary divisors.
 * @author Georg Fischer
 */
public class A247825 extends FilterPositionSequence {

  /** Construct the sequence. */
  public A247825() {
    super(1, 1, new Combiner(new A188999(), new A034448(), Combiner.SUBTRACT), (n, t) -> t.equals(Z.valueOf(n)));
  }
}
