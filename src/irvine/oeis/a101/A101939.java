package irvine.oeis.a101;

import irvine.math.function.Functions;
import irvine.math.z.Z;
import irvine.oeis.FilterSequence;
import irvine.oeis.LambdaSequence;

/**
 * A101939 Numbers n with omega(n) &gt; omega of 3 nearest larger and 3 nearest smaller neighbors.
 * @author Gregory Morse
 */
public class A101939 extends FilterSequence {

  /** Construct the sequence. */
  public A101939() {
    super(1, new LambdaSequence(1, Z::valueOf), n ->
      Functions.OMEGA.z(n).compareTo(Functions.OMEGA.z(n.subtract(1)).max(Functions.OMEGA.z(n
        .subtract(2))).max(Functions.OMEGA.z(n.subtract(3))).max(Functions.OMEGA.z(n
        .add(1))).max(Functions.OMEGA.z(n.add(2))).max(Functions.OMEGA.z(n.add(3)))) > 0);
  }
}
