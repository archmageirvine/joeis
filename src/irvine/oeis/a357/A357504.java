package irvine.oeis.a357;

import irvine.math.function.Functions;
import irvine.oeis.TwoParameterFormSequence;

/**
 * A357504 Numbers that are the sum of two distinct triangular numbers.
 * @author Gregory Morse
 */
public class A357504 extends TwoParameterFormSequence {

  /** Construct the sequence. */
  public A357504() {
    super(1, 0, 1, (i, j) -> i < j ? Functions.TRIANGULAR.z(i).add(Functions.TRIANGULAR.z(j)) : null);
  }
}
