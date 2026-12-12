package irvine.oeis.a323;

import irvine.math.z.Z;
import irvine.oeis.FilterSequence;
import irvine.oeis.a056.A056239;
import irvine.oeis.transform.TupleTransformSequence;

/**
 * A323528 Numbers whose sum of prime indices is a perfect square.
 * @author Gregory Morse
 */
public class A323528 extends FilterSequence {

  /** Construct the sequence. */
  public A323528() {
    super(1, new TupleTransformSequence(1, (n, v) -> {
      final Z s = v[0];
      return s.isSquare() ? Z.valueOf(n) : Z.ZERO;
    }, "", new A056239()), NONZERO);
  }
}
