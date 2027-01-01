package irvine.oeis.a154;

import irvine.oeis.FilterSequence;

/**
 * A154548 Averages of twin prime pairs of A154546.
 * @author Gregory Morse
 */
public class A154548 extends FilterSequence {

  /** Construct the sequence. */
  public A154548() {
    super(1, new A154546(), n -> n.subtract(1).isProbablePrime() && n.add(1).isProbablePrime());
  }
}
