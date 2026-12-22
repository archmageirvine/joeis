package irvine.oeis.a216;

import irvine.math.function.Functions;
import irvine.math.z.Z;
import irvine.oeis.LambdaSequence;

/**
 * A216522 Integers of the form 2*x + 3*y with nonnegative x and y, with repetitions.
 * @author Gregory Morse
 */
public class A216522 extends LambdaSequence {

  /** Construct the sequence. */
  public A216522() {
    super(0, n -> Functions.SQRT.z(Z.valueOf(12).multiply(n).add(4)).subtract(2));
  }
}
