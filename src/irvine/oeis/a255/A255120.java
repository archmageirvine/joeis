package irvine.oeis.a255;

import irvine.oeis.transform.BlockLengthTransform;

/**
 * A255120 After the first zero, numbers from 0 to A255071(n)-1 followed by numbers from 0 to A255071(n+1)-1, etc.
 * @author Gregory Morse
 */
public class A255120 extends BlockLengthTransform {

  /** Construct the sequence. */
  public A255120() {
    super(new A255071(), Mode.INCREASING);
  }
}
