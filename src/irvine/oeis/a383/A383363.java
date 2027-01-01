package irvine.oeis.a383;

import irvine.factor.factor.Jaguar;
import irvine.math.z.Z;
import irvine.oeis.FilterSequence;
import irvine.oeis.a002.A002808;

/**
 * A383363 Composite numbers k all of whose proper divisors have binary weights that are not equal to the binary weight of k.
 * @author Gregory Morse
 */
public class A383363 extends FilterSequence {

  /** Construct the sequence. */
  public A383363() {
    super(1, new A002808(), n -> {
      for (final Z d : Jaguar.factor(n).divisors()) {
        if (!d.equals(n) && d.bitCount() == n.bitCount()) {
          return false;
        }
      }
      return true;
    });
  }
}
