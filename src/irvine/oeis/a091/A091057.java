package irvine.oeis.a091;

import irvine.math.function.Functions;
import irvine.oeis.LambdaSequence;
import irvine.oeis.a242.A242106;

/**
 * A091057 Number of n X n matrices over symbol set {1,...,n^2} equivalent under any permutation of row, columns or the symbol set.
 * @author Gregory Morse
 */
public class A091057 extends LambdaSequence {

  /** Construct the sequence. */
  public A091057() {
    super(0, n -> Functions.SUM.z(A242106.row(Math.toIntExact(n))));
  }
}
