package irvine.oeis.a302;

import irvine.math.function.Functions;
import irvine.oeis.FilterSequence;
import irvine.oeis.a000.A000027;

/**
 * A302768 Numbers k whose sum and product of digits are substrings of k.
 * @author Gregory Morse
 */
public class A302768 extends FilterSequence {

  /** Construct the sequence. */
  public A302768() {
    super(1, new A000027(), n -> n.toString().contains(Functions.DIGIT_SUM.z(n).toString()) && n.toString().contains(Functions.DIGIT_PRODUCT.z(n).toString()));
  }
}
