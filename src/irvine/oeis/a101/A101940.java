package irvine.oeis.a101;

import irvine.math.function.Functions;
import irvine.math.z.Z;
import irvine.oeis.FilterSequence;
import irvine.oeis.LambdaSequence;

/**
 * A101940 Numbers n with omega(n) &lt; omega of 3 nearest larger and 3 nearest smaller neighbors.
 * @author Gregory Morse
 */
public class A101940 extends FilterSequence {

  /** Construct the sequence. */
  public A101940() {
    super(1, new LambdaSequence(1, Z::valueOf), n ->
      Functions.OMEGA.z(n).compareTo(Functions.OMEGA.z(n.subtract(1)).min(Functions.OMEGA.z(n
        .subtract(2))).min(Functions.OMEGA.z(n.subtract(3))).min(Functions.OMEGA.z(n
        .add(1))).min(Functions.OMEGA.z(n.add(2))).min(Functions.OMEGA.z(n.add(3)))) < 0);
  }
}
