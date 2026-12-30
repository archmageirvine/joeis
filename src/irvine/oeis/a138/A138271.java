package irvine.oeis.a138;

import irvine.oeis.a135.A135902;

/**
 * A138271 Triangle T, read by rows, where column k of T = column 0 of T^(k+1) for k&gt;0, with column 0 of T = column 0 of T^4 shift right.
 * @author Gregory Morse
 */
public class A138271 extends A135902 {

  /** Construct the sequence. */
  public A138271() {
    super(4);
  }
}
