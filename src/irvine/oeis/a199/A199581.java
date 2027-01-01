package irvine.oeis.a199;

import irvine.oeis.triangle.CentralTermSequence;

/**
 * A199581 Central terms of the triangle in A199333: a(n) = A199333(2*n,n).
 * @author Gregory Morse
 */
public class A199581 extends CentralTermSequence {

  /** Construct the sequence. */
  public A199581() {
    super(0, new A199333());
  }
}
