package irvine.oeis.a334;

import irvine.math.function.Functions;
import irvine.math.z.Z;
import irvine.oeis.LambdaSequence;

/**
 * A334592 Number of zeros in XOR-triangle with first row generated from the binary expansion of n.
 * @author Gregory Morse
 */
public class A334592 extends LambdaSequence {

  private static Z zeros(final long n) {
    final Z word = Z.valueOf(n);
    return Functions.TRIANGULAR.z(word.bitLength()).subtract(A334593.ones(n));
  }

  /** Construct the sequence. */
  public A334592() {
    super(1, A334592::zeros);
  }
}
