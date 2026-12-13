package irvine.oeis.a095;

import irvine.math.z.Zeckendorf;
import irvine.oeis.FilterSequence;
import irvine.oeis.a001.A001477;

/**
 * A095880 Numbers whose lazy Fibonacci representation has an even number of summands.
 * @author Gregory Morse
 */
public class A095880 extends FilterSequence {

  /** Construct the sequence. */
  public A095880() {
    super(1, new A001477(), n -> (Zeckendorf.dual(n).bitCount() & 1) == 0);
  }
}
