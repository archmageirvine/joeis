package irvine.oeis.a271;

import irvine.math.function.Functions;
import irvine.oeis.FilterSequence;
import irvine.oeis.a006.A006881;

/**
 * A271568 Squarefree semiprimes n such that phi(n) - 1 is prime.
 * @author Gregory Morse
 */
public class A271568 extends FilterSequence {

  /** Construct the sequence. */
  public A271568() {
    super(1, new A006881(), n -> Functions.PHI.z(n).subtract(1).isProbablePrime());
  }
}
