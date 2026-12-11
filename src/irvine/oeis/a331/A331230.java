package irvine.oeis.a331;

import irvine.math.z.Z;
import irvine.oeis.FilterSequence;
import irvine.oeis.a045.A045778;
import irvine.oeis.transform.SimpleTransformSequence;

/**
 * A331230 Numbers k such that the number of factorizations of k into distinct factors &gt; 1 is odd.
 * @author Gregory Morse
 */
public class A331230 extends FilterSequence {

  /** Construct the sequence. */
  public A331230() {
    super(1, new SimpleTransformSequence(new A045778(), (n, v) -> ODD.test(v) ? Z.valueOf(n) : Z.ZERO), NONZERO);
  }
}
