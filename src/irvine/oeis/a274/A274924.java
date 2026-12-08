package irvine.oeis.a274;

import irvine.oeis.SquareSpiralSpoke;

/**
 * A274924 East spoke of spiral in A274640.
 * @author Gregory Morse
 */
public class A274924 extends SquareSpiralSpoke {

  /** Construct the sequence. */
  public A274924() {
    super(0, new A274640(), 1, 0, true);
  }
}
