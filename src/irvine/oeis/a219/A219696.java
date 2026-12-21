package irvine.oeis.a219;

import irvine.math.function.Functions;
import irvine.math.z.Z;
import irvine.oeis.FilterSequence;
import irvine.oeis.a000.A000027;

/**
 * A219696 Numbers k such that the trajectory of 3k + 1 under the '3x + 1' map reaches k.
 * @author Gregory Morse
 */
public class A219696 extends FilterSequence {

  /** Construct the sequence. */
  public A219696() {
    super(1, new A000027(), n -> {
      for (Z k = n.multiply(3).add(1); !k.isOne(); k = Functions.COLLATZ.z(k)) {
        if (k.equals(n)) {
          return true;
        }
      }
      return n.isOne();
    });
  }
}
