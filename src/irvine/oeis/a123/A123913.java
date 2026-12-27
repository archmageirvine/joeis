package irvine.oeis.a123;

import irvine.math.z.Z;
import irvine.oeis.FiniteSequence;
import irvine.oeis.a126.A126691;

/**
 * A123913 Semiprimes with prime factors summing up to 100.
 * @author Georg Fischer
 * @author Gregory Morse
 */
public class A123913 extends FiniteSequence {

  /** Construct the sequence. */
  public A123913() {
    super(0, FINITE, new Z[0]);
    for (final Z p : new A126691().getInitTerms()) {
      if (p.longValueExact() <= 50) {
        add(p.multiply(Z.valueOf(100).subtract(p)));
      }
    }
  }
}
