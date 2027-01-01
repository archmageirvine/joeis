package irvine.oeis.a192;

import irvine.math.z.Z;
import irvine.oeis.FilterSequence;
import irvine.oeis.a000.A000290;

/**
 * A192689 Squares for which no final group of decimal digits less than the total forms a square.
 * @author Gregory Morse
 */
public class A192689 extends FilterSequence {

  /** Construct the sequence. */
  public A192689() {
    super(1, new A000290(), n -> {
      if (n.compareTo(Z.TEN) < 0) {
        return false;
      }
      for (Z d = Z.TEN; d.compareTo(n) <= 0; d = d.multiply(10)) {
        if (n.mod(d).isSquare()) {
          return false;
        }
      }
      return true;
    });
  }
}
