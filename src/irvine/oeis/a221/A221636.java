package irvine.oeis.a221;

import irvine.math.function.Functions;
import irvine.math.z.Z;
import irvine.oeis.FilterSequence;
import irvine.oeis.a005.A005408;

/**
 * A221636 Odd numbers n with the property that Collatz (3x+1) trajectory of n contains exactly four terms that are divisible by 5.
 * @author Gregory Morse
 */
public class A221636 extends FilterSequence {

  /** Construct the sequence. */
  public A221636() {
    super(1, new A005408(), n -> {
      int count = 0;
      for (Z k = n; !k.isOne(); k = Functions.COLLATZ.z(k)) {
        if (k.mod(5) == 0) {
          ++count;
        }
      }
      return count == 4;
    });
  }
}
