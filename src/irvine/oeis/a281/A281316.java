package irvine.oeis.a281;

import irvine.math.function.Functions;
import irvine.oeis.FilterSequence;
import irvine.oeis.a000.A000040;

/**
 * A281316 Prime number p such that the decimal representation of its binary reflected Gray code is also a prime.
 * @author Gregory Morse
 */
public class A281316 extends FilterSequence {

  /** Construct the sequence. */
  public A281316() {
    super(1, new A000040(), k -> Functions.GRAY_ENCODE.z(k).isProbablePrime());
  }
}
