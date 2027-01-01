package irvine.oeis.a174;

import irvine.math.function.Functions;
import irvine.oeis.FilterSequence;
import irvine.oeis.a001.A001477;

/**
 * A174800 Number whose product of digits is a square.
 * @author Gregory Morse
 */
public class A174800 extends FilterSequence {

  /** Construct the sequence. */
  public A174800() {
    super(0, new A001477(), k -> Functions.DIGIT_PRODUCT.z(k).isSquare());
  }
}
