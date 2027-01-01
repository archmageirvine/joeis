package irvine.oeis.a112;

import irvine.math.function.Functions;
import irvine.oeis.FilterSequence;
import irvine.oeis.a002.A002808;

/**
 * A112017 Composite solutions of the form 4k+3 of the equation (*): sigma(phi(sigma(x)))=phi(sigma(phi(x))).
 * @author Gregory Morse
 */
public class A112017 extends FilterSequence {

  /** Construct the sequence. */
  public A112017() {
    super(1, new A002808(), n -> n.mod(4) == 3 && Functions.SIGMA1.z(Functions.PHI.z(Functions.SIGMA1.z(n))).equals(Functions.PHI.z(Functions.SIGMA1.z(Functions.PHI.z(n)))));
  }
}
