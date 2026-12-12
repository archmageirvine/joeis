package irvine.oeis.a207;

import irvine.math.z.FibonacciWord;
import irvine.math.z.Zeckendorf;
import irvine.oeis.FilterSequence;
import irvine.oeis.a000.A000027;

/**
 * A207870
 * @author Gregory Morse
 */
public class A207870 extends FilterSequence {

  /** Construct the sequence. */
  public A207870() {
    super(1, new A000027(), n -> FibonacciWord.atMinusOne(Zeckendorf.encode(n)).isZero());
  }
}
