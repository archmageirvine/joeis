package irvine.oeis.a324;

import irvine.math.z.Z;
import irvine.oeis.FilterSequence;
import irvine.oeis.a056.A056239;
import irvine.oeis.transform.TupleTransformSequence;

/**
 * A324851 Numbers &gt; 1 divisible by the sum of their prime indices.
 * @author Gregory Morse
 */
public class A324851 extends FilterSequence {

  /** Construct the sequence. */
  public A324851() {
    super(1, new TupleTransformSequence(1, (n, v) -> {
      final Z s = v[0];
      return !s.isZero() && Z.valueOf(n).mod(s).isZero() ? Z.valueOf(n) : Z.ZERO;
    }, "", new A056239()), NONZERO);
  }
}
