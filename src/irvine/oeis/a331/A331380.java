package irvine.oeis.a331;

import irvine.math.z.Z;
import irvine.oeis.FilterSequence;
import irvine.oeis.a001.A001414;
import irvine.oeis.a056.A056239;
import irvine.oeis.transform.TupleTransformSequence;

/**
 * A331380 Numbers whose sum of prime factors is divisible by their sum of prime indices.
 * @author Gregory Morse
 */
public class A331380 extends FilterSequence {

  /** Construct the sequence. */
  public A331380() {
    super(1, new TupleTransformSequence(1, (n, v) -> {
      final Z s = v[0];
      final Z r = v[1];
      return !s.isZero() && r.mod(s).isZero() ? Z.valueOf(n) : Z.ZERO;
    }, "", new A056239(), new A001414()), NONZERO);
  }
}
