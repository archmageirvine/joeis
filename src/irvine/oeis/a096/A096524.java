package irvine.oeis.a096;

import irvine.math.z.Z;
import irvine.oeis.FilterSequence;
import irvine.oeis.a000.A000027;

/**
 * A096524 Numbers n such that n.0.n+1 is prime, where '.' represents concatenation. Or, n such that 10^(k+1)*n + n + 1 is prime, where k is the number of digits in n.
 * @author Gregory Morse
 */
public class A096524 extends FilterSequence {

  /** Construct the sequence. */
  public A096524() {
    super(1, new A000027(), k -> new Z(k.toString() + '0' + k).add(1).isProbablePrime());
  }
}
