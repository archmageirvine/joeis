package irvine.oeis.a339;

import irvine.math.z.Z;
import irvine.oeis.FilterSequence;
import irvine.oeis.a010.A010061;

/**
 * A339216 Numbers k such that k and k+2 are both binary self numbers (A010061).
 * @author Gregory Morse
 */
public class A339216 extends FilterSequence {

  /** Construct the sequence. */
  public A339216() {
    super(1, new A010061(), t -> {
      final Z n = t.add(2);
      for (int j = 1; j <= n.bitLength(); ++j) {
        if (n.subtract(j).bitCount() == j) {
          return false;
        }
      }
      return true;
    });
  }
}
