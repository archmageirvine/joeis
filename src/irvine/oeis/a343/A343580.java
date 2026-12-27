package irvine.oeis.a343;

import irvine.math.z.Z;
import irvine.oeis.FilterIndexSequence;
import irvine.oeis.a021.A021009;
import irvine.oeis.transform.SimpleTransformSequence;

/**
 * A343580 a(n) = abs(A021009(n, floor(n/2))).
 * @author Gregory Morse
 */
public class A343580 extends SimpleTransformSequence {

  /** Construct the sequence. */
  public A343580() {
    super(0, new FilterIndexSequence(0, new A021009(), 0, n -> Z.valueOf(n * (n + 1L) / 2 + n / 2)), Z::abs);
  }
}
