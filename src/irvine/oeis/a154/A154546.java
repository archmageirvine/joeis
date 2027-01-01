package irvine.oeis.a154;

import irvine.oeis.FilterSequence;
import irvine.oeis.a001.A001477;

/**
 * A154546 Numbers n in A154276.
 * @author Gregory Morse
 */
public class A154546 extends FilterSequence {

  /** Construct the sequence. */
  public A154546() {
    super(1, new A001477(), n -> n.multiply(81).subtract(72).multiply(n).add(17).isProbablePrime());
  }
}
