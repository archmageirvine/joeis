package irvine.oeis.a331;

import irvine.math.z.Z;
import irvine.oeis.FilterSequence;
import irvine.oeis.a001.A001414;
import irvine.oeis.a003.A003963;
import irvine.oeis.transform.TupleTransformSequence;

/**
 * A331384 Numbers whose sum of prime factors is equal to their product of prime indices.
 * @author Gregory Morse
 */
public class A331384 extends FilterSequence {

  /** Construct the sequence. */
  public A331384() {
    super(1, new TupleTransformSequence(1, (n, v) -> {
      final Z p = v[0];
      final Z r = v[1];
      return r.equals(p) ? Z.valueOf(n) : Z.ZERO;
    }, "", new A003963(), new A001414()), NONZERO);
  }
}
