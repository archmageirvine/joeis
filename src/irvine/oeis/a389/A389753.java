package irvine.oeis.a389;

import irvine.factor.factor.Jaguar;
import irvine.oeis.FilterSequence;
import irvine.oeis.a303.A303946;

/**
 * A389753 Nonsquarefree numbers that are not perfect powers that exceed the square of their squarefree kernel.
 * @author Gregory Morse
 */
public class A389753 extends FilterSequence {

  /** Construct the sequence. */
  public A389753() {
    super(1, new A303946(), n -> Jaguar.factor(n).squareFreeKernel().square().compareTo(n) < 0);
  }
}
