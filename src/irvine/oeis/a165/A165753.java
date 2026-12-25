package irvine.oeis.a165;

import irvine.math.z.Z;
import irvine.oeis.a000.A000045;
import irvine.oeis.transform.SimpleTransformSequence;

/**
 * A165753 Number of trailing zeros in sequence of factorials of Fibonacci numbers.
 * @author Gregory Morse
 */
public class A165753 extends SimpleTransformSequence {

  /** Construct the sequence. */
  public A165753() {
    super(1, new A000045().skip(1), n -> {
      Z count = Z.ZERO;
      for (Z k = n.divide(5); !k.isZero(); k = k.divide(5)) {
        count = count.add(k);
      }
      return count;
    });
  }
}
