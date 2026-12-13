package irvine.oeis.a329;

import irvine.math.z.Zeckendorf;
import irvine.oeis.FilterSequence;
import irvine.oeis.a000.A000027;

/**
 * A329852 Numbers having twice as many 1's in their binary expansion as terms in their Zeckendorf expansion.
 * @author Gregory Morse
 */
public class A329852 extends FilterSequence {

  /** Construct the sequence. */
  public A329852() {
    super(1, new A000027(), n -> n.bitCount() == 2 * Zeckendorf.encode(n).bitCount());
  }
}
