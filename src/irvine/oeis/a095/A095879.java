package irvine.oeis.a095;

import irvine.math.z.Zeckendorf;
import irvine.oeis.FilterSequence;
import irvine.oeis.a000.A000027;

/**
 * A095879 Numbers whose lazy Fibonacci representation has an odd number of summands.
 * @author Gregory Morse
 */
public class A095879 extends FilterSequence {

  /** Construct the sequence. */
  public A095879() {
    super(1, new A000027(), n -> (Zeckendorf.dual(n).bitCount() & 1) == 1);
  }
}
