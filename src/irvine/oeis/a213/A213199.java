package irvine.oeis.a213;

import irvine.math.function.Functions;
import irvine.math.z.Z;
import irvine.oeis.FilterSequence;
import irvine.oeis.a000.A000027;

/**
 * A213199 Numbers k whose Collatz (3x+1) trajectory includes at least one term that is greater than k.
 * @author Gregory Morse
 */
public class A213199 extends FilterSequence {

  /** Construct the sequence. */
  public A213199() {
    super(1, new A000027(), n -> {
      for (Z k = n; !k.isOne(); k = Functions.COLLATZ.z(k)) {
        if (k.compareTo(n) > 0) {
          return true;
        }
      }
      return false;
    });
  }
}
