package irvine.oeis.a331;

import irvine.math.z.Z;
import irvine.oeis.FilterSequence;
import irvine.oeis.a045.A045778;
import irvine.oeis.transform.SimpleTransformSequence;

/**
 * A331231 Numbers k such that the number of factorizations of k into distinct factors &gt; 1 is even.
 * @author Gregory Morse
 */
public class A331231 extends FilterSequence {

  /** Construct the sequence. */
  public A331231() {
    super(1, new SimpleTransformSequence(new A045778(), (n, v) -> EVEN.test(v) ? Z.valueOf(n) : Z.ZERO), NONZERO);
  }
}
