package irvine.oeis.a125;

import irvine.math.function.Functions;
import irvine.oeis.FilterSequence;
import irvine.oeis.a000.A000027;

/**
 * A125309 Numbers n such that twice the sum of the prime factors of n equals the product of the digits of n.
 * @author Gregory Morse
 */
public class A125309 extends FilterSequence {

  /** Construct the sequence. */
  public A125309() {
    super(1, new A000027(), k -> Functions.DIGIT_PRODUCT.z(k).equals(Functions.SOPF.z(k).multiply2()));
  }
}
