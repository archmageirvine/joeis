package irvine.oeis.a219;

import irvine.math.z.Z;
import irvine.oeis.a001.A001156;
import irvine.oeis.transform.SimpleTransformSequence;

/**
 * A219610 Number of ways n can be written as sum of squares &lt; n.
 * @author Gregory Morse
 */
public class A219610 extends SimpleTransformSequence {

  /** Construct the sequence. */
  public A219610() {
    super(0, new A001156(), (n, v) -> n > 0 && Z.valueOf(n).isSquare() ? v.subtract(1) : v);
  }
}
