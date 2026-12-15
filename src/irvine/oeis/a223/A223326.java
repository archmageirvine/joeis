package irvine.oeis.a223;

import irvine.oeis.SkewGridColorings;

/**
 * A223326
 * @author Gregory Morse
 */
public class A223326 extends SkewGridColorings {

  /** Construct the sequence. */
  public A223326() {
    super(icosahedron(), -6, true);
  }
}
