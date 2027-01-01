package irvine.oeis.a154;

import irvine.oeis.FilterSequence;
import irvine.oeis.a000.A000027;

/**
 * A154503 Numbers n of A144571.
 * @author Gregory Morse
 */
public class A154503 extends FilterSequence {

  /** Construct the sequence. */
  public A154503() {
    super(1, new A000027(), n -> n.multiply(81).subtract(90).multiply(n).add(26).isProbablePrime());
  }
}
