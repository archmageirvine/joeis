package irvine.oeis.a325;

import irvine.math.z.Z;
import irvine.oeis.FilterSequence;
import irvine.oeis.a000.A000005;
import irvine.oeis.a056.A056239;
import irvine.oeis.transform.TupleTransformSequence;

/**
 * A325796 Numbers with at least as many divisors as the sum of their prime indices.
 * @author Gregory Morse
 */
public class A325796 extends FilterSequence {

  /** Construct the sequence. */
  public A325796() {
    super(1, new TupleTransformSequence(1, (n, v) -> {
      final Z s = v[0];
      final Z d = v[1];
      return d.compareTo(s) >= 0 ? Z.valueOf(n) : Z.ZERO;
    }, "", new A056239(), new A000005()), NONZERO);
  }
}
