package irvine.oeis.a306;

import irvine.math.function.Functions;
import irvine.oeis.FilterSequence;
import irvine.oeis.a000.A000027;

/**
 * A306313 Numbers such that the product of their digits is equal to 10 times the sum of their prime factors, without multiplicity.
 * @author Gregory Morse
 */
public class A306313 extends FilterSequence {

  /** Construct the sequence. */
  public A306313() {
    super(1, new A000027(), k -> Functions.DIGIT_PRODUCT.z(k).equals(Functions.SOPF.z(k).multiply(10)));
  }
}
