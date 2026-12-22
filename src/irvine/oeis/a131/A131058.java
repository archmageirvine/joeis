package irvine.oeis.a131;

import irvine.math.function.Functions;
import irvine.math.z.Z;
import irvine.oeis.FilterSequence;
import irvine.oeis.LambdaSequence;

/**
 * A131058 List of numbers n whose reverse, R(n), is not less than n.
 * @author Gregory Morse
 */
public class A131058 extends FilterSequence {

  /** Construct the sequence. */
  public A131058() {
    super(1, new LambdaSequence(0, Z::valueOf), n -> Functions.REVERSE.z(10, n).compareTo(n) >= 0);
  }
}
