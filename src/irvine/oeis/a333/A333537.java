package irvine.oeis.a333;

import irvine.math.function.Functions;
import irvine.oeis.a332.A332559;
import irvine.oeis.transform.SimpleTransformSequence;

/**
 * A333537 Greatest prime factor of A332559.
 * @author Gregory Morse
 */
public class A333537 extends SimpleTransformSequence {

  /** Construct the sequence. */
  public A333537() {
    super(1, new A332559(), Functions.GPF::z);
  }
}
