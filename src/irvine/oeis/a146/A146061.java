package irvine.oeis.a146;

import irvine.oeis.a000.A000009;
import irvine.oeis.triangle.Eigentriangle;

/**
 * A146061 Eigentriangle, row sums = A000009, the number of partitions of n into odd parts.
 * @author Gregory Morse
 */
public class A146061 extends Eigentriangle {

  /** Construct the sequence. */
  public A146061() {
    super(1, new A000009().skip(1), Input.SUMS);
  }
}
