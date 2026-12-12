package irvine.oeis.a134;

import irvine.math.z.Zeckendorf;
import irvine.oeis.FilterSequence;
import irvine.oeis.a000.A000027;

/**
 * A134860
 * @author Gregory Morse
 */
public class A134860 extends FilterSequence {

  /** Construct the sequence. */
  public A134860() {
    super(1, new A000027(), n -> Zeckendorf.encode(n).mod(8) == 5);
  }
}
