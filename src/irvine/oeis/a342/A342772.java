package irvine.oeis.a342;

import irvine.math.z.Z;
import irvine.oeis.LambdaSequence;
import irvine.oeis.a177.A177028;

/**
 * A342772 Row sums of triangle A177028.
 * @author Gregory Morse
 */
public class A342772 extends LambdaSequence {

  /** Construct the sequence. */
  public A342772() {
    super(3, n -> A177028.row(n).stream().reduce(Z.ZERO, Z::add));
  }
}
