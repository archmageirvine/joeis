package irvine.oeis.a329;

import irvine.math.z.Z;
import irvine.oeis.a053.A053392;
import irvine.oeis.transform.SimpleTransformSequence;

/**
 * A329623 The absolute value of the difference between n and A053392(n), the concatenation of the sums of every pair of consecutive digits of n.
 * @author Gregory Morse
 */
public class A329623 extends SimpleTransformSequence {

  /** Construct the sequence. */
  public A329623() {
    super(0, new A053392(), (n, v) -> Z.valueOf(n).subtract(v).abs());
  }
}
