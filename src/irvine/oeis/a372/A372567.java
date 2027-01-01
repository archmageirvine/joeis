package irvine.oeis.a372;

import irvine.math.z.Z;
import irvine.oeis.FilterSequence;

/**
 * A372567 Odd numbers k such that k, sigma(k) and A003961(k) have a common divisor larger than 1, where A003961(n) is fully multiplicative function with a(prime(i)) = prime(i+1).
 * @author Gregory Morse
 */
public class A372567 extends FilterSequence {

  /** Construct the sequence. */
  public A372567() {
    super(1, new A372566(), Z::isOdd);
  }
}
