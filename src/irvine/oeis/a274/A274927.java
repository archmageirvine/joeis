package irvine.oeis.a274;

import irvine.oeis.SquareSpiralSpoke;

/**
 * A274927 Northwest spoke of spiral in A274640.
 * @author Gregory Morse
 */
public class A274927 extends SquareSpiralSpoke {

  /** Construct the sequence. */
  public A274927() {
    super(0, new A274640(), -1, 1, true);
  }
}
