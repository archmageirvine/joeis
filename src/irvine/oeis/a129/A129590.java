package irvine.oeis.a129;

import irvine.math.function.Functions;
import irvine.oeis.FilterSequence;
import irvine.oeis.a000.A000027;

/**
 * A129590 Numbers k such that prime(k) + 2*(k-1)*prime(k-1) is prime.
 * @author Gregory Morse
 */
public class A129590 extends FilterSequence {

  /** Construct the sequence. */
  public A129590() {
    super(1, new A000027(), k -> k.isOne() || Functions.PRIME.z(k).add(k.subtract(1).multiply2().multiply(Functions.PRIME.z(k.subtract(1)))).isProbablePrime());
  }
}
