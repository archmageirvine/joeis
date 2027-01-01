package irvine.oeis.a342;

import irvine.oeis.FilterSequence;
import irvine.oeis.a005.A005349;

/**
 * A342650 Numbers divisible both by their nonzero individual digits and by the sum of their digits.
 * @author Gregory Morse
 */
public class A342650 extends FilterSequence {

  /** Construct the sequence. */
  public A342650() {
    super(1, new A005349(), n -> {
      for (final char c : n.toString().toCharArray()) {
        if (c != '0' && n.mod(c - '0') != 0) {
          return false;
        }
      }
      return true;
    });
  }
}
