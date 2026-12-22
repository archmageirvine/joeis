package irvine.oeis.a101;

import irvine.math.function.Functions;
import irvine.math.z.Z;
import irvine.oeis.FilterSequence;
import irvine.oeis.LambdaSequence;

/**
 * A101938 Numbers n with omega(n) &lt; omega of 2 nearest larger and 2 nearest smaller neighbors.
 * @author Gregory Morse
 */
public class A101938 extends FilterSequence {

  /** Construct the sequence. */
  public A101938() {
    super(1, new LambdaSequence(1, Z::valueOf), n ->
      Functions.OMEGA.z(n).compareTo(Functions.OMEGA.z(n.subtract(1)).min(Functions.OMEGA.z(n
        .subtract(2))).min(Functions.OMEGA.z(n.add(1))).min(Functions.OMEGA.z(n.add(2)))) < 0);
  }
}
