package irvine.oeis.a325;

import irvine.math.z.Z;
import irvine.oeis.FilterSequence;
import irvine.oeis.a000.A000005;
import irvine.oeis.a056.A056239;
import irvine.oeis.transform.TupleTransformSequence;

/**
 * A325792 Positive integers with as many proper divisors as the sum of their prime indices.
 * @author Gregory Morse
 */
public class A325792 extends FilterSequence {

  /** Construct the sequence. */
  public A325792() {
    super(1, new TupleTransformSequence(1, (n, v) -> {
      final Z s = v[0];
      final Z d = v[1];
      return d.subtract(1).equals(s) ? Z.valueOf(n) : Z.ZERO;
    }, "", new A056239(), new A000005()), NONZERO);
  }
}
