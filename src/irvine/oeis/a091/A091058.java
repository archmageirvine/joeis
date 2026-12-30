package irvine.oeis.a091;

import irvine.oeis.LambdaSequence;
import irvine.oeis.a242.A242095;

/**
 * A091058 Number of n X n matrices over symbol set {1,...,n} equivalent under any permutation of row, columns or the symbol set.
 * @author Gregory Morse
 */
public class A091058 extends LambdaSequence {

  /** Construct the sequence. */
  public A091058() {
    super(0, n -> {
      final int k = Math.toIntExact(n);
      return A242095.count(k, k, k);
    });
  }
}
