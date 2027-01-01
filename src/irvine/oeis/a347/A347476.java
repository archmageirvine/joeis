package irvine.oeis.a347;

import irvine.math.z.Z;
import irvine.oeis.FilterSequence;
import irvine.oeis.a000.A000027;

/**
 * A347476 Numbers which give a prime number when 0's and 1's are interchanged in their binary representation.
 * @author Gregory Morse
 */
public class A347476 extends FilterSequence {

  /** Construct the sequence. */
  public A347476() {
    super(1, new A000027(), k -> Z.ONE.shiftLeft(k.bitLength()).subtract(1).subtract(k).isProbablePrime());
  }
}
