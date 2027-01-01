package irvine.oeis.a393;

import irvine.math.function.Functions;
import irvine.oeis.a392.A392505;
import irvine.oeis.transform.TupleTransformSequence;

/**
 * A393471 The radical value of the product of adjacent terms of A392505.
 * @author Gregory Morse
 */
public class A393471 extends TupleTransformSequence {

  /** Construct the sequence. */
  public A393471() {
    super(1, (n, v) -> Functions.RAD.z(v[0].multiply(v[1])), "", new A392505(), PREVIOUS);
  }
}
