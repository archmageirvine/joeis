package irvine.oeis.a352;

import irvine.math.function.Functions;
import irvine.oeis.FilterSequence;
import irvine.oeis.a000.A000027;

/**
 * A352463 Numbers k with the property that the product of the digits of k starts k.
 * @author Gregory Morse
 */
public class A352463 extends FilterSequence {

  /** Construct the sequence. */
  public A352463() {
    super(1, new A000027(), n -> n.toString().startsWith(Functions.DIGIT_PRODUCT.z(n).toString()));
  }
}
