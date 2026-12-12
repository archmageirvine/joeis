package irvine.oeis.a344;

import irvine.math.z.Z;
import irvine.oeis.FilterSequence;
import irvine.oeis.a001.A001222;
import irvine.oeis.a056.A056239;
import irvine.oeis.transform.TupleTransformSequence;

/**
 * A344292 Numbers m whose sum of prime indices A056239(m) is even and is at most twice the number of prime factors counted with multiplicity A001222(m).
 * @author Gregory Morse
 */
public class A344292 extends FilterSequence {

  /** Construct the sequence. */
  public A344292() {
    super(1, new TupleTransformSequence(1, (n, v) -> {
      final Z s = v[0];
      final Z o = v[1];
      return s.isEven() && s.compareTo(o.multiply2()) <= 0 ? Z.valueOf(n) : Z.ZERO;
    }, "", new A056239(), new A001222()), NONZERO);
  }
}
