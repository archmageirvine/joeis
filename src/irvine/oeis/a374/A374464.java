package irvine.oeis.a374;

import irvine.math.function.Functions;
import irvine.oeis.FilterPositionSequence;
import irvine.oeis.a003.A003973;

/**
 * A374464 Numbers k such that the odd parts of k and sigma(A003961(k)) are equal, where A003961 is fully multiplicative function with a(prime(i)) = prime(i+1), and sigma is the sum of divisors function.
 * @author Gregory Morse
 */
public class A374464 extends FilterPositionSequence {

  /** Construct the sequence. */
  public A374464() {
    super(1, 1, new A003973(), (k, s) -> Functions.MAKE_ODD.z(k).equals(s.makeOdd()));
  }
}
