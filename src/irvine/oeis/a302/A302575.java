package irvine.oeis.a302;

import irvine.math.function.Functions;
import irvine.math.z.Z;
import irvine.oeis.FilterSequence;
import irvine.oeis.a000.A000027;

/**
 * A302575 Numbers x which are the concatenation of y and the product of the digits of y.
 * @author Gregory Morse
 */
public class A302575 extends FilterSequence {

  /** Construct the sequence. */
  public A302575() {
    super(1, new A000027(), n -> {
      final String s = n.toString();
      for (int k = 1; k < s.length(); ++k) {
        if (Functions.DIGIT_PRODUCT.z(new Z(s.substring(0, k))).toString().equals(s.substring(k))) {
          return true;
        }
      }
      return false;
    });
  }
}
