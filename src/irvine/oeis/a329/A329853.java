package irvine.oeis.a329;

import irvine.math.z.Zeckendorf;
import irvine.oeis.FilterSequence;
import irvine.oeis.a000.A000027;

/**
 * A329853
 * @author Gregory Morse
 */
public class A329853 extends FilterSequence {

  /** Construct the sequence. */
  public A329853() {
    super(1, new A000027(), n -> 2 * n.bitCount() == Zeckendorf.encode(n).bitCount());
  }
}
