package irvine.oeis.a373;

import irvine.math.function.Functions;
import irvine.oeis.a000.A000111;
import irvine.oeis.transform.SimpleTransformSequence;

/**
 * A373430 Row sums of A373431.
 * @author Gregory Morse
 */
public class A373430 extends SimpleTransformSequence {

  /** Construct the sequence. */
  public A373430() {
    super(0, new A000111(), (n, v) -> v.multiply(Functions.CATALAN.z(n)));
  }
}
