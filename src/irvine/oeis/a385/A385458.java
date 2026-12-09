package irvine.oeis.a385;

import irvine.math.z.Z;
import irvine.oeis.a010.A010048;
import irvine.oeis.transform.SimpleTransformSequence;

/**
 * A385458 Triangle read by rows: T(n,k) = exponent of the highest power of 2 dividing each Fibonomial coefficient fibonomial(n, k).
 * fibonomial(n, k).
 * @author Gregory Morse
 */
public class A385458 extends SimpleTransformSequence {

  /** Construct the sequence. */
  public A385458() {
    super(new A010048(), k -> Z.valueOf(k.getLowestSetBit()));
  }
}
