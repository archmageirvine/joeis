package irvine.oeis.a325;

import irvine.math.z.Z;
import irvine.oeis.FilterSequence;
import irvine.oeis.a000.A000005;
import irvine.oeis.a056.A056239;
import irvine.oeis.transform.TupleTransformSequence;

/**
 * A325793 Positive integers whose number of divisors is equal to their sum of prime indices.
 * @author Gregory Morse
 */
public class A325793 extends FilterSequence {

  /** Construct the sequence. */
  public A325793() {
    super(1, new TupleTransformSequence(1, (n, v) -> {
      final Z s = v[0];
      final Z d = v[1];
      return d.equals(s) ? Z.valueOf(n) : Z.ZERO;
    }, "", new A056239(), new A000005()), NONZERO);
  }
}
