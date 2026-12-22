package irvine.oeis.a101;

import irvine.math.function.Functions;
import irvine.math.z.Z;
import irvine.oeis.FilterSequence;
import irvine.oeis.LambdaSequence;

/**
 * A101934 Numbers n with omega(n) smaller than omega(n-1) and omega(n+1).
 * @author Gregory Morse
 */
public class A101934 extends FilterSequence {

  /** Construct the sequence. */
  public A101934() {
    super(1, new LambdaSequence(1, Z::valueOf), n ->
      Functions.OMEGA.z(n).compareTo(Functions.OMEGA.z(n.subtract(1)).min(Functions.OMEGA.z(n
        .add(1)))) < 0);
  }
}
