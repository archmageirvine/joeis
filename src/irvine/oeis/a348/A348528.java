package irvine.oeis.a348;

import irvine.math.predicate.Predicates;
import irvine.math.z.Z;
import irvine.oeis.a024.A024940;
import irvine.oeis.transform.SimpleTransformSequence;

/**
 * A348528 Number of partitions of n into two or more distinct triangular numbers.
 * @author Gregory Morse
 */
public class A348528 extends SimpleTransformSequence {

  /** Construct the sequence. */
  public A348528() {
    super(0, new A024940(), (n, t) -> n == 0 ? Z.ZERO : Predicates.TRIANGULAR.is(n) ? t.subtract(1) : t);
  }
}
