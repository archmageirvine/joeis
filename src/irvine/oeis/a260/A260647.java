package irvine.oeis.a260;

import irvine.math.function.Functions;
import irvine.oeis.TwoParameterFormSequence;

/**
 * A260647 Numbers that are the sum of two distinct nonzero triangular numbers.
 * @author Gregory Morse
 */
public class A260647 extends TwoParameterFormSequence {

  /** Construct the sequence. */
  public A260647() {
    super(1, 1, 2, (i, j) -> i < j ? Functions.TRIANGULAR.z(i).add(Functions.TRIANGULAR.z(j)) : null);
  }
}
