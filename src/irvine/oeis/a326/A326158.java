package irvine.oeis.a326;

import irvine.math.predicate.Predicates;
import irvine.math.z.Z;
import irvine.oeis.FilterSequence;
import irvine.oeis.a001.A001222;
import irvine.oeis.a003.A003963;
import irvine.oeis.a056.A056239;
import irvine.oeis.transform.TupleTransformSequence;

/**
 * A326158 Nonprime squarefree numbers whose product of prime indices is divisible by their sum of prime indices.
 * @author Gregory Morse
 */
public class A326158 extends FilterSequence {

  /** Construct the sequence. */
  public A326158() {
    super(1, new TupleTransformSequence(1, (n, v) -> {
      final Z s = v[0];
      final Z p = v[1];
      final Z o = v[2];
      return o.compareTo(Z.ONE) > 0 && Predicates.SQUARE_FREE.is(n) && !s.isZero() && p.mod(s).isZero() ? Z.valueOf(n) : Z.ZERO;
    }, "", new A056239(), new A003963(), new A001222()), NONZERO);
  }
}
