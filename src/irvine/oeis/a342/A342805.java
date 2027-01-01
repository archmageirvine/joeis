package irvine.oeis.a342;

import irvine.math.z.Z;
import irvine.oeis.LambdaSequence;
import irvine.oeis.a177.A177028;

/**
 * A342805 a(n) = (1/n)*(product of the terms of the n-th row of A177028).
 * @author Gregory Morse
 */
public class A342805 extends LambdaSequence {

  /** Construct the sequence. */
  public A342805() {
    super(3, n -> A177028.row(n).stream().reduce(Z.ONE, Z::multiply).divide(n));
  }
}
