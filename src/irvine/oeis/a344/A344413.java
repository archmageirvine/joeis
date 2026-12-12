package irvine.oeis.a344;

import irvine.math.z.Z;
import irvine.oeis.FilterSequence;
import irvine.oeis.a001.A001222;
import irvine.oeis.a056.A056239;
import irvine.oeis.transform.TupleTransformSequence;

/**
 * A344413 Numbers n whose sum of prime indices A056239(n) is even and is at least twice the number of prime factors A001222(n).
 * @author Gregory Morse
 */
public class A344413 extends FilterSequence {

  /** Construct the sequence. */
  public A344413() {
    super(1, new TupleTransformSequence(1, (n, v) -> {
      final Z s = v[0];
      final Z o = v[1];
      return s.isEven() && s.compareTo(o.multiply2()) >= 0 ? Z.valueOf(n) : Z.ZERO;
    }, "", new A056239(), new A001222()), NONZERO);
  }
}
