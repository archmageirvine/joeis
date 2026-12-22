package irvine.oeis.a333;

import irvine.math.function.Functions;
import irvine.math.z.Z;
import irvine.oeis.FilterSequence;
import irvine.oeis.LambdaSequence;

/**
 * A333038 Numbers m such that sigma(m) &lt;= sigma(m-1).
 * @author Gregory Morse
 */
public class A333038 extends FilterSequence {

  /** Construct the sequence. */
  public A333038() {
    super(1, new LambdaSequence(2, Z::valueOf), n -> Functions.SIGMA.z(1, n).compareTo(Functions.SIGMA.z(1, n.subtract(1))) <= 0);
  }
}
