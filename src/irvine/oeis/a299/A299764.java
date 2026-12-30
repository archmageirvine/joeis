package irvine.oeis.a299;

import irvine.math.partition.FactorizationSubsets;
import irvine.math.z.Z;
import irvine.oeis.LambdaSequence;

/**
 * A299764 Number of special products of factorizations of n into factors &gt; 1.
 * @author Gregory Morse
 */
public class A299764 extends LambdaSequence {

  /** Construct the sequence. */
  public A299764() {
    super(1, n -> FactorizationSubsets.products(Z.valueOf(n), true));
  }
}
