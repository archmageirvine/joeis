package irvine.oeis.a301;

import irvine.math.partition.FactorizationSubsets;
import irvine.math.z.Z;
import irvine.oeis.LambdaSequence;

/**
 * A301856 Number of subset-products (greater than 1) of factorizations of n into factors greater than 1.
 * @author Gregory Morse
 */
public class A301856 extends LambdaSequence {

  /** Construct the sequence. */
  public A301856() {
    super(1, n -> FactorizationSubsets.products(Z.valueOf(n), false));
  }
}
