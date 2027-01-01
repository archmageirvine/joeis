package irvine.oeis.a228;

import irvine.factor.factor.Jaguar;
import irvine.math.z.Z;
import irvine.oeis.FilterSequence;
import irvine.oeis.a005.A005408;

/**
 * A228436 Odd n such that n*d are both odious (A000069) or both evil (A001969) for every divisor d of n.
 * @author Gregory Morse
 */
public class A228436 extends FilterSequence {

  /** Construct the sequence. */
  public A228436() {
    super(1, new A005408(), n -> {
      for (final Z d : Jaguar.factor(n).divisors()) {
        if ((n.multiply(d).bitCount() & 1) != (n.bitCount() & 1)) {
          return false;
        }
      }
      return true;
    });
  }
}
