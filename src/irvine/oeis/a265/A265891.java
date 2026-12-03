package irvine.oeis.a265;

import irvine.oeis.a001.A001813;
import irvine.oeis.a005.A005408;
import irvine.oeis.transform.FactorialBaseLeadingDigitSequence;
import irvine.oeis.transform.MultiTransformSequence;

/**
 * A265891 a(n) = A099563(A000407(n)); the most significant digit in factorial base representation of (2n+1)! / n!.
 * @author Gregory Morse
 */
public class A265891 extends FactorialBaseLeadingDigitSequence {

  /** Construct the sequence. */
  public A265891() {
    super(0, new MultiTransformSequence(0, (self, n) -> self.s(0).multiply(self.s(1)), "", new A001813(), new A005408()));
  }
}
