package irvine.oeis.a328;

import java.util.List;
import java.util.TreeSet;

import irvine.math.group.UnitGroup;
import irvine.math.z.InverseEuler;
import irvine.math.z.Z;
import irvine.oeis.LambdaSequence;

/**
 * A328412 Number of solutions to (Z/mZ)* = C_2 X C_(2n), where (Z/mZ)* is the multiplicative group of integers modulo m.
 * @author Gregory Morse
 */
public class A328412 extends LambdaSequence {

  static TreeSet<Z> solutions(final Z n) {
    final List<Z> factors = List.of(Z.TWO, n.multiply2());
    final TreeSet<Z> solutions = InverseEuler.inversePhi(n.shiftLeft(2));
    solutions.removeIf(k -> !UnitGroup.invariantFactors(k).equals(factors));
    return solutions;
  }

  /** Construct the sequence. */
  public A328412() {
    super(1, n -> Z.valueOf(solutions(Z.valueOf(n)).size()));
  }
}
