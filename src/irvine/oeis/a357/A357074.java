package irvine.oeis.a357;

import irvine.math.function.Functions;
import irvine.math.z.Z;
import irvine.oeis.FilterSequence;
import irvine.oeis.LambdaSequence;

/**
 * A357074 Numbers sandwiched between a pair of numbers each with exactly two prime factors (counted without multiplicity).
 * @author Gregory Morse
 */
public class A357074 extends FilterSequence {

  /** Construct the sequence. */
  public A357074() {
    super(1, new LambdaSequence(1, Z::valueOf), n ->
      Functions.OMEGA.z(n.add(1)).equals(Z.valueOf(2)) && Functions.OMEGA.z(n
        .subtract(1)).equals(Z.valueOf(2)));
  }
}
