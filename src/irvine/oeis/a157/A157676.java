package irvine.oeis.a157;

import irvine.math.function.Functions;
import irvine.oeis.FilterSequence;
import irvine.oeis.a000.A000027;

/**
 * A157676 Numbers n such that n + (product of digits of n) is prime.
 * @author Gregory Morse
 */
public class A157676 extends FilterSequence {

  /** Construct the sequence. */
  public A157676() {
    super(1, new A000027(), n -> n.add(Functions.DIGIT_PRODUCT.z(n)).isProbablePrime());
  }
}
