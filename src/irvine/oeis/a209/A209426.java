package irvine.oeis.a209;

import irvine.oeis.triangle.CentralTermSequence;

/**
 * A209426 Central terms of triangle A209424.
 * @author Gregory Morse
 */
public class A209426 extends CentralTermSequence {

  /** Construct the sequence. */
  public A209426() {
    super(0, new A209424());
  }
}
