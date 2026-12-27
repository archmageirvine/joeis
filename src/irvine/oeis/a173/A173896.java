package irvine.oeis.a173;

import irvine.factor.util.FactorUtils;
import irvine.math.function.Functions;
import irvine.math.z.Z;
import irvine.oeis.FiniteSequence;

/**
 * A173896 Exponents in the prime factorization of 43252003274489856000, the number of possible moves for a 3 X 3 X 3 Rubik's Cube: 2^27 * 3^14 * 5^3 * 7^2 * 11^1.
 * @author Georg Fischer
 * @author Gregory Morse
 */
public class A173896 extends FiniteSequence {

  /** Construct the sequence. */
  public A173896() {
    // Corner and edge permutations have matching parity; all but one
    // corner twist and all but one edge flip are independent.
    super(1, FINITE, FactorUtils.primeSignature(Functions.FACTORIAL.z(8).multiply(Functions.FACTORIAL.z(12))
      .multiply(Z.THREE.pow(7)).shiftLeft(10)));
  }
}
