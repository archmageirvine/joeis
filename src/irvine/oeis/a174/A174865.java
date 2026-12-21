package irvine.oeis.a174;

import irvine.math.function.Functions;
import irvine.math.z.Z;
import irvine.oeis.FilterSequence;
import irvine.oeis.LambdaSequence;

/**
 * A174865 Odd abundant numbers whose abundance is even.
 * @author Gregory Morse
 */
public class A174865 extends FilterSequence {

  /** Construct the sequence. */
  public A174865() {
    super(1, new LambdaSequence(0, k -> Z.valueOf(k).multiply(2).add(1)), n ->
      (Functions.SIGMA.z(1, n).compareTo(n.multiply(2)) > 0) && Functions.SIGMA.z(1, n).isEven());
  }
}
