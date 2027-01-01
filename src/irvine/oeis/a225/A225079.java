package irvine.oeis.a225;

import irvine.math.function.Functions;
import irvine.oeis.FilterSequence;
import irvine.oeis.a000.A000027;

/**
 * A225079 Numbers n such that n^2 plus (sum of digits of n^2)^2 is prime.
 * @author Gregory Morse
 */
public class A225079 extends FilterSequence {

  /** Construct the sequence. */
  public A225079() {
    super(1, new A000027(), n -> n.square().add(Functions.DIGIT_SUM.z(n.square()).square()).isProbablePrime());
  }
}
