package irvine.oeis.a326;

import irvine.math.z.Z;
import irvine.oeis.FilterSequence;
import irvine.oeis.a003.A003963;
import irvine.oeis.a056.A056239;
import irvine.oeis.transform.TupleTransformSequence;

/**
 * A326149 Numbers whose product of prime indices is divisible by their sum of prime indices.
 * @author Gregory Morse
 */
public class A326149 extends FilterSequence {

  /** Construct the sequence. */
  public A326149() {
    super(1, new TupleTransformSequence(1, (n, v) -> {
      final Z s = v[0];
      final Z p = v[1];
      return !s.isZero() && p.mod(s).isZero() ? Z.valueOf(n) : Z.ZERO;
    }, "", new A056239(), new A003963()), NONZERO);
  }
}
