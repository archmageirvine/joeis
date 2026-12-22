package irvine.oeis.a326;

import irvine.math.function.Functions;
import irvine.math.z.Z;
import irvine.oeis.FilterSequence;
import irvine.oeis.LambdaSequence;

/**
 * A326133 Numbers n for which sigma(n) &gt; A005187(n).
 * @author Gregory Morse
 */
public class A326133 extends FilterSequence {

  /** Construct the sequence. */
  public A326133() {
    super(1, new LambdaSequence(1, Z::valueOf), n ->
      Functions.SIGMA.z(1, n).compareTo(n.multiply(2).subtract(n
        .multiply(2).toString(2).chars().filter(_digit -> _digit == Character.forDigit(1,
        2)).count())) > 0);
  }
}
