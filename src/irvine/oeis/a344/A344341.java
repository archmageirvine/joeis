package irvine.oeis.a344;

import irvine.math.function.Functions;
import irvine.oeis.FilterSequence;
import irvine.oeis.a000.A000027;

/**
 * A344341 Gray-code Niven numbers: numbers divisible by the number of 1's in their binary reflected Gray code (A005811).
 * @author Gregory Morse
 */
public class A344341 extends FilterSequence {

  /** Construct the sequence. */
  public A344341() {
    super(1, new A000027(), k -> k.mod(Functions.GRAY_ENCODE.z(k).bitCount()) == 0);
  }
}
