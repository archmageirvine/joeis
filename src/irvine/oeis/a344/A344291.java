package irvine.oeis.a344;

import irvine.math.z.Z;
import irvine.oeis.FilterSequence;
import irvine.oeis.a001.A001222;
import irvine.oeis.a056.A056239;
import irvine.oeis.transform.TupleTransformSequence;

/**
 * A344291 Numbers whose sum of prime indices is at least twice their number of prime indices (counted with multiplicity).
 * @author Gregory Morse
 */
public class A344291 extends FilterSequence {

  /** Construct the sequence. */
  public A344291() {
    super(1, new TupleTransformSequence(1, (n, v) -> {
      final Z s = v[0];
      final Z o = v[1];
      return s.compareTo(o.multiply2()) >= 0 ? Z.valueOf(n) : Z.ZERO;
    }, "", new A056239(), new A001222()), NONZERO);
  }
}
