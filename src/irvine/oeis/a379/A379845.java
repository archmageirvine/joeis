package irvine.oeis.a379;

import irvine.math.predicate.Predicates;
import irvine.math.z.Z;
import irvine.oeis.FilterSequence;
import irvine.oeis.a003.A003963;
import irvine.oeis.a056.A056239;
import irvine.oeis.transform.TupleTransformSequence;

/**
 * A379845 Even squarefree numbers x such that the product of prime indices of x is a multiple of the sum of prime indices of x.
 * @author Gregory Morse
 */
public class A379845 extends FilterSequence {

  /** Construct the sequence. */
  public A379845() {
    super(1, new TupleTransformSequence(1, (n, v) -> {
      final Z s = v[0];
      final Z p = v[1];
      return (n & 1) == 0 && Predicates.SQUARE_FREE.is(n) && !s.isZero() && p.mod(s).isZero() ? Z.valueOf(n) : Z.ZERO;
    }, "", new A056239(), new A003963()), NONZERO);
  }
}
