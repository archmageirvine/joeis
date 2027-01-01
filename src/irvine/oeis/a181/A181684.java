package irvine.oeis.a181;

import irvine.math.function.Functions;
import irvine.oeis.FilterSequence;
import irvine.oeis.a000.A000027;

/**
 * A181684 Numbers n such that the sum of the cube of digits of n^n is a prime.
 * @author Gregory Morse
 */
public class A181684 extends FilterSequence {

  /** Construct the sequence. */
  public A181684() {
    super(1, new A000027(), n -> Functions.DIGIT_SUM_CUBES.z(n.pow(n.longValueExact())).isProbablePrime());
  }
}
