package irvine.oeis.a207;

import irvine.math.z.FibonacciWord;
import irvine.math.z.Zeckendorf;
import irvine.oeis.FilterSequence;
import irvine.oeis.a000.A000027;

/**
 * A207871 Numbers matched to Zeckendorf polynomials divisible by x^2 + 1.
 * @author Gregory Morse
 */
public class A207871 extends FilterSequence {

  /** Construct the sequence. */
  public A207871() {
    super(1, new A000027(), n -> FibonacciWord.dividesByCyclotomic4(Zeckendorf.encode(n)));
  }
}
