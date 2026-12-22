package irvine.oeis.a161;

import irvine.math.function.Functions;
import irvine.math.z.Z;
import irvine.oeis.FilterSequence;
import irvine.oeis.LambdaSequence;

/**
 * A161152 Positive integers n such that {the number of (non-leading) 0's in the binary representation of n} is coprime to n.
 * @author Gregory Morse
 */
public class A161152 extends FilterSequence {

  /** Construct the sequence. */
  public A161152() {
    super(1, new LambdaSequence(1, Z::valueOf), n ->
      Functions.GCD.z(Z.valueOf(n.toString(2).chars().filter(_digit -> _digit == Character.forDigit(0,
        2)).count()), n).equals(Z.valueOf(1)));
  }
}
