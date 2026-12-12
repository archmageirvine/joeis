package irvine.oeis.a380;

import irvine.math.z.Z;
import irvine.oeis.FilterSequence;
import irvine.oeis.a003.A003963;
import irvine.oeis.a056.A056239;
import irvine.oeis.transform.TupleTransformSequence;

/**
 * A380217 Numbers whose product of prime indices is a multiple of their sum of prime indices plus one.
 * @author Gregory Morse
 */
public class A380217 extends FilterSequence {

  /** Construct the sequence. */
  public A380217() {
    super(1, new TupleTransformSequence(1, (n, v) -> {
      final Z s = v[0];
      final Z p = v[1];
      return p.mod(s.add(1)).isZero() ? Z.valueOf(n) : Z.ZERO;
    }, "", new A056239(), new A003963()), NONZERO);
  }
}
