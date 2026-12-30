package irvine.oeis.a348;

import irvine.math.predicate.Predicates;
import irvine.math.z.Z;
import irvine.oeis.a007.A007294;
import irvine.oeis.transform.SimpleTransformSequence;

/**
 * A348526 Number of partitions of n into two or more triangular numbers.
 * @author Gregory Morse
 */
public class A348526 extends SimpleTransformSequence {

  /** Construct the sequence. */
  public A348526() {
    super(0, new A007294(), (n, t) -> n == 0 ? Z.ZERO : Predicates.TRIANGULAR.is(n) ? t.subtract(1) : t);
  }
}
