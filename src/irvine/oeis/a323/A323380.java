package irvine.oeis.a323;

import irvine.math.function.Functions;
import irvine.math.z.Z;
import irvine.oeis.FilterSequence;
import irvine.oeis.LambdaSequence;

/**
 * A323380 Odd n such that sigma(n) &gt; sigma(n+1) and sigma(n) &gt; sigma(n-1), sigma = A000203.
 * @author Gregory Morse
 */
public class A323380 extends FilterSequence {

  /** Construct the sequence. */
  public A323380() {
    super(1, new LambdaSequence(0, k -> Z.valueOf(k).multiply(2).add(1)), n ->
      (Functions.SIGMA.z(1, n).compareTo(Functions.SIGMA.z(1, n.add(1))) > 0) && (Functions.SIGMA.z(1, n)
        .compareTo(Functions.SIGMA.z(1, n.subtract(1))) > 0));
  }
}
