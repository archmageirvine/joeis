package irvine.oeis.a274;

import irvine.oeis.SquareSpiralSpoke;

/**
 * A274930 South spoke of spiral in A274640.
 * @author Gregory Morse
 */
public class A274930 extends SquareSpiralSpoke {

  /** Construct the sequence. */
  public A274930() {
    super(0, new A274640(), 0, -1, true);
  }
}
