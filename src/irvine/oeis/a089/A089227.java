package irvine.oeis.a089;

import irvine.math.function.Functions;
import irvine.math.z.Z;
import irvine.oeis.FilterSequence;
import irvine.oeis.LambdaSequence;

/**
 * A089227 Numbers k such that 1 + k*ds(k) is prime, where ds(k) is the sum of digits of k.
 * @author Gregory Morse
 */
public class A089227 extends FilterSequence {

  /** Construct the sequence. */
  public A089227() {
    super(1, new LambdaSequence(1, Z::valueOf), n -> n.multiply(Functions.DIGIT_SUM.z(10, n)).add(1).isProbablePrime());
  }
}
