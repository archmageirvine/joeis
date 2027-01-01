package irvine.oeis.a267;

import irvine.math.function.Functions;
import irvine.math.z.Z;
import irvine.oeis.LambdaSequence;

/**
 * A267238 Sum of the triangular numbers whose indices are the digits of n.
 * @author Gregory Morse
 */
public class A267238 extends LambdaSequence {

  /** Construct the sequence. */
  public A267238() {
    super(1, n -> Z.valueOf(n.toString().chars().map(d -> Functions.TRIANGULAR.i(d - 48)).sum()));
  }
}
