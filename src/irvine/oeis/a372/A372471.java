package irvine.oeis.a372;

import irvine.oeis.a000.A000040;
import irvine.oeis.base.BinaryIndexRows;

/**
 * A372471 Irregular triangle read by rows where row n lists the binary indices of the n-th prime number.
 * @author Gregory Morse
 */
public class A372471 extends BinaryIndexRows {

  /** Construct the sequence. */
  public A372471() {
    super(1, new A000040(), p -> p);
  }
}
