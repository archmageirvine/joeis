package irvine.oeis.a223;

import irvine.oeis.SkewGridColorings;

/**
 * A223321
 * @author Gregory Morse
 */
public class A223321 extends SkewGridColorings {

  /** Construct the sequence. */
  public A223321() {
    super(icosahedron(), -1, true);
  }
}
