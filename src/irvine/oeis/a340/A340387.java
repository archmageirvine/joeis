package irvine.oeis.a340;

import irvine.math.z.Z;
import irvine.oeis.FilterSequence;
import irvine.oeis.a001.A001222;
import irvine.oeis.a056.A056239;
import irvine.oeis.transform.TupleTransformSequence;

/**
 * A340387 Numbers whose sum of prime indices is twice their number, counted with multiplicity in both cases.
 * @author Gregory Morse
 */
public class A340387 extends FilterSequence {

  /** Construct the sequence. */
  public A340387() {
    super(1, new TupleTransformSequence(1, (n, v) -> {
      final Z s = v[0];
      final Z o = v[1];
      return s.equals(o.multiply2()) ? Z.valueOf(n) : Z.ZERO;
    }, "", new A056239(), new A001222()), NONZERO);
  }
}
