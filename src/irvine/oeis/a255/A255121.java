package irvine.oeis.a255;

import irvine.oeis.transform.BlockLengthTransform;

/**
 * A255121 After zero, each n occurs A255071(n) times.
 * @author Gregory Morse
 */
public class A255121 extends BlockLengthTransform {

  /** Construct the sequence. */
  public A255121() {
    super(new A255071(), Mode.BLOCK_NUMBER);
  }
}
