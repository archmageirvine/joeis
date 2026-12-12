package irvine.oeis.a323;

import irvine.math.z.Z;
import irvine.oeis.FilterSequence;
import irvine.oeis.a056.A056239;
import irvine.oeis.transform.TupleTransformSequence;

/**
 * A323527 Numbers whose sum of prime indices is not a perfect square.
 * @author Gregory Morse
 */
public class A323527 extends FilterSequence {

  /** Construct the sequence. */
  public A323527() {
    super(1, new TupleTransformSequence(1, (n, v) -> {
      final Z s = v[0];
      return !s.isSquare() ? Z.valueOf(n) : Z.ZERO;
    }, "", new A056239()), NONZERO);
  }
}
