package irvine.oeis.a375;

import irvine.math.function.Functions;
import irvine.math.z.Z;
import irvine.oeis.FilterSequence;
import irvine.oeis.a005.A005408;

/**
 * A375937 Odd numbers which are the largest odd number in their Collatz trajectory.
 * @author Gregory Morse
 */
public class A375937 extends FilterSequence {

  /** Construct the sequence. */
  public A375937() {
    super(1, new A005408(), n -> {
      Z x = n;
      while (!x.equals(Z.ONE)) {
        x = Functions.COLLATZ.z(x).makeOdd();
        if (x.compareTo(n) > 0) {
          return false;
        }
      }
      return true;
    });
  }
}
