package irvine.oeis.a348;

import irvine.math.predicate.Predicates;
import irvine.math.z.Z;
import irvine.oeis.a003.A003108;
import irvine.oeis.transform.SimpleTransformSequence;

/**
 * A348522 Number of partitions of n into two or more cubes.
 * @author Gregory Morse
 */
public class A348522 extends SimpleTransformSequence {

  /** Construct the sequence. */
  public A348522() {
    super(0, new A003108(), (n, t) -> n == 0 ? Z.ZERO : Predicates.CUBE.is(n) ? t.subtract(1) : t);
  }
}
