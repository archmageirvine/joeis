package irvine.oeis.a333;

import irvine.math.z.Z;
import irvine.oeis.LambdaSequence;

/**
 * A333861 The sum of the Hamming weights of the elements of the Collatz orbit of n.
 * @author Gregory Morse
 */
public class A333861 extends LambdaSequence {

  /** Construct the sequence. */
  public A333861() {
    super(1, n -> {
      Z m = Z.valueOf(n);
      long sum = 1;
      while (!m.isOne()) {
        sum += m.bitCount();
        m = m.isOdd() ? m.multiply(3).add(1) : m.divide2();
      }
      return Z.valueOf(sum);
    });
  }
}
