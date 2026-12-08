package irvine.oeis.a385;

import irvine.math.z.Z;
import irvine.oeis.transform.SimpleTransformSequence;

/**
 * A385627 Table read by rows: T(n, k) = (binomial(n, k) * fibonomial(n, k)) mod 2.
 * @author Gregory Morse
 */
public class A385627 extends SimpleTransformSequence {

  /** Construct the sequence. */
  public A385627() {
    super(new A385626(), k -> Z.valueOf(k.mod(2)));
  }
}
